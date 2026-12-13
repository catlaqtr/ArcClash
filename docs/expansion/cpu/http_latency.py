"""E7: round-trip time of the match commands through HTTP, PostgreSQL and the CPU (local only).

Plays development matches on dev-e5-wave4 against every difficulty (random personality and deck)
with fixed simple choices and times each command. The participant token stays in memory and is
never printed. Usage: python -I http_latency.py <matches per difficulty> (backend on 127.0.0.1:8081
with development content enabled; the matches are development matches, excluded from statistics).
"""
import json, urllib.request, secrets, time, sys
B="http://127.0.0.1:8081"
def call(method, path, body=None, token=None, key=None):
    req=urllib.request.Request(B+path, method=method, data=None if body is None else json.dumps(body).encode())
    req.add_header("Content-Type","application/json")
    if token: req.add_header("Authorization","Bearer "+token)
    if key: req.add_header("Idempotency-Key",key)
    t=time.perf_counter()
    with urllib.request.urlopen(req) as r: out=json.load(r)
    return out, (time.perf_counter()-t)*1000
times={}
def rec(d,k,v): times.setdefault((d,k),[]).append(v)
stances=["ATTACK","DEFENSE","SPEED"]
matches=int(sys.argv[1])
for d in ["beginner","easy","normal","hard","expert"]:
    for i in range(matches):
        c,ms=call("POST","/api/matches",{"mode":"QUICK_DUEL","developmentPack":"dev-e5-wave4","cpu":{"difficulty":d,"personality":"random","deck":"random"}},key=secrets.token_urlsafe(24))
        rec(d,"create (CPU drafts its first pick)",ms)
        tok=c["participantToken"]; mid=c["matchId"]; m=c["match"]
        while m["status"]!="MATCH_COMPLETE":
            a=m["awaiting"]; s=m["setNumber"]
            if a=="YOUR_DRAFT_PICK":
                m,ms=call("POST",f"/api/matches/{mid}/draft-picks",{"setNumber":s,"pickNumber":m["draft"]["pickNumber"],"characterId":m["draft"]["currentOffer"][0]["id"]},tok); rec(d,"draft pick",ms)
            elif a=="YOUR_MAGIC_SELECTION":
                ids=[x["id"] for x in m["magic"]["deck"]][:2]
                m,ms=call("POST",f"/api/matches/{mid}/magic-selection",{"setNumber":s,"magicIds":ids},tok); rec(d,"magic selection (CPU commits duel 1)",ms)
            elif a=="YOUR_EVENT_CHOICE":
                ev=m["eventChoice"][0]["id"]
                m,ms=call("POST",f"/api/matches/{mid}/event-choice",{"setNumber":s,"duelNumber":(m["duelNumber"] or 0)+1,"eventId":ev},tok); rec(d,"event choice (CPU commits)",ms)
            elif a=="YOUR_DUEL_SUBMISSION":
                free=[(r.get("id") or r["character"]["id"]) for r in m["roster"] if not r.get("played")]
                m,ms=call("POST",f"/api/matches/{mid}/duel-submissions",{"setNumber":s,"duelNumber":m["duelNumber"],"characterId":free[0],"stance":stances[m["duelNumber"]%3]},tok); rec(d,"duel submission (resolve; CPU may choose the event and commit)",ms)
            else:
                raise SystemExit("unexpected awaiting "+str(a)+" "+str(m["status"]))
        assert m["opponent"]["cpu"]["strategy"] is not None
def pct(v,p):
    v=sorted(v); return v[max(0,min(len(v)-1,int(-(-p*len(v)//1))-1))]
print("| Difficulty | Command | Count | p50 ms | p95 ms | max ms |\n|---|---|---|---|---|---|")
for (d,k),v in times.items():
    print(f"| {d} | {k} | {len(v)} | {pct(v,0.5):.1f} | {pct(v,0.95):.1f} | {max(v):.1f} |")
