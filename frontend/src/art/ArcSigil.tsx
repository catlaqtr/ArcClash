import { useSvgId } from './useSvgId';

/** The ArcClash mark: a broken arc crossed by two clashing blades. Original placeholder art. */
export function ArcSigil({
  size = 64,
  className,
  title,
}: {
  size?: number | string;
  className?: string;
  title?: string;
}) {
  const id = useSvgId('sg');
  return (
    <svg
      viewBox="0 0 100 100"
      width={size}
      height={size}
      className={className}
      role={title === undefined ? undefined : 'img'}
      aria-hidden={title === undefined ? true : undefined}
      focusable="false"
    >
      {title !== undefined && <title>{title}</title>}
      <defs>
        <linearGradient id={`${id}-gold`} x1="0" y1="0" x2="0" y2="1">
          <stop offset="0" stopColor="#fff1cf" />
          <stop offset="0.45" stopColor="#f0cd85" />
          <stop offset="1" stopColor="#a8742a" />
        </linearGradient>
        <radialGradient id={`${id}-core`} cx="0.5" cy="0.5" r="0.5">
          <stop offset="0" stopColor="#ffe9b8" stopOpacity="0.9" />
          <stop offset="1" stopColor="#ffe9b8" stopOpacity="0" />
        </radialGradient>
      </defs>
      <circle cx="50" cy="50" r="22" fill={`url(#${id}-core)`} />
      <g fill="none" stroke={`url(#${id}-gold)`} strokeLinecap="round">
        <path d="M22 70A34 34 0 0 1 38 18" strokeWidth="6" />
        <path d="M62 18a34 34 0 0 1 16 52" strokeWidth="6" />
        <path d="M30 79a34 34 0 0 0 40 0" strokeWidth="3" />
      </g>
      <g fill={`url(#${id}-gold)`} stroke="#3a2608" strokeWidth="1.2" strokeLinejoin="round">
        <path d="M24 16l6-2 38 52-4 4Z" />
        <path d="M76 16l-6-2-38 52 4 4Z" />
        <path d="M28 66l8 8-6 6-3-3-5 5-3-3 5-5-3-3Z" />
        <path d="M72 66l-8 8 6 6 3-3 5 5 3-3-5-5 3-3Z" />
        <path d="M50 38l7 9-7 9-7-9Z" />
      </g>
    </svg>
  );
}
