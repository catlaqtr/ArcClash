# syntax=docker/dockerfile:1
#
# The ArcClash frontend as a container for LOCAL DEVELOPMENT ONLY (ADR-0002). Serves the
# production build with `vite preview` (strict Content Security Policy and security headers from
# vite.config.ts) and proxies /api to the backend named by ARCCLASH_API_TARGET. Built and started
# by the `app` profile of ../compose.yaml.

# Keep in step with .nvmrc; the build stops if they differ.
FROM node:26.14.0-slim
WORKDIR /app
RUN chown node:node /app
USER node
COPY --chown=node:node package.json package-lock.json .npmrc .nvmrc ./
RUN test "v$(cat .nvmrc)" = "$(node --version)" \
 || { echo "Dockerfile Node $(node --version) differs from .nvmrc $(cat .nvmrc)"; exit 1; }
RUN --mount=type=cache,target=/home/node/.npm,uid=1000,gid=1000 npm ci
COPY --chown=node:node . .
RUN npm run build
EXPOSE 4173
CMD ["npx", "vite", "preview", "--host", "0.0.0.0"]
