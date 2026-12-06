import type { SVGProps } from 'react';

import type { Stance } from '../api/schemas';

type IconProps = Omit<SVGProps<SVGSVGElement>, 'children'> & { readonly title?: string };

function Svg({ title, children, ...rest }: IconProps & { children: React.ReactNode }) {
  return (
    <svg
      viewBox="0 0 24 24"
      width="1em"
      height="1em"
      fill="currentColor"
      aria-hidden={title === undefined ? true : undefined}
      role={title === undefined ? undefined : 'img'}
      focusable="false"
      {...rest}
    >
      {title !== undefined && <title>{title}</title>}
      {children}
    </svg>
  );
}

/** Attack: a blade. */
export function BladeIcon(props: IconProps) {
  return (
    <Svg {...props}>
      <path d="M19.8 2.2 21.8 4.2 10.9 15.1 8.9 13.1Z" />
      <path d="M7.3 12.5 11.5 16.7 10.1 18.1 8.6 16.6 5.4 19.8 6.1 20.5 4.7 21.9 2.1 19.3 3.5 17.9 4.2 18.6 7.4 15.4 5.9 13.9Z" />
      <path d="M19.8 2.2 22 2l-.2 2.2Z" opacity="0.7" />
    </Svg>
  );
}

/** Defense: a shield. */
export function ShieldIcon(props: IconProps) {
  return (
    <Svg {...props}>
      <path d="M12 2 20.5 5v6.2c0 5.3-3.6 9.3-8.5 10.8C7.1 20.5 3.5 16.5 3.5 11.2V5Z" />
      <path d="M12 4.6v15.1c3.6-1.4 6.2-4.5 6.2-8.5V6.6Z" fill="rgb(255 255 255 / 0.28)" />
    </Svg>
  );
}

/** Speed: a gust. */
export function GustIcon(props: IconProps) {
  return (
    <Svg {...props} fill="none" stroke="currentColor" strokeWidth="2.4" strokeLinecap="round">
      <path d="M3 8h11.5a3 3 0 1 0-3-3" />
      <path d="M3 12.5h16a3 3 0 1 1-3 3" />
      <path d="M3 17h7" />
    </Svg>
  );
}

export function StanceIcon({ stance, ...props }: IconProps & { readonly stance: Stance }) {
  switch (stance) {
    case 'ATTACK':
      return <BladeIcon {...props} />;
    case 'DEFENSE':
      return <ShieldIcon {...props} />;
    case 'SPEED':
      return <GustIcon {...props} />;
  }
}

/** A die: shown when the server changed a stance at random. */
export function DiceIcon(props: IconProps) {
  return (
    <Svg {...props}>
      <path d="M5 3h14a2 2 0 0 1 2 2v14a2 2 0 0 1-2 2H5a2 2 0 0 1-2-2V5a2 2 0 0 1 2-2Zm2.5 3a1.5 1.5 0 1 0 0 3 1.5 1.5 0 0 0 0-3Zm9 0a1.5 1.5 0 1 0 0 3 1.5 1.5 0 0 0 0-3ZM12 10.5a1.5 1.5 0 1 0 0 3 1.5 1.5 0 0 0 0-3ZM7.5 15a1.5 1.5 0 1 0 0 3 1.5 1.5 0 0 0 0-3Zm9 0a1.5 1.5 0 1 0 0 3 1.5 1.5 0 0 0 0-3Z" />
    </Svg>
  );
}

export function SwapIcon(props: IconProps) {
  return (
    <Svg
      {...props}
      fill="none"
      stroke="currentColor"
      strokeWidth="2.2"
      strokeLinecap="round"
      strokeLinejoin="round"
    >
      <path d="M4 8h14l-4-4" />
      <path d="M20 16H6l4 4" />
    </Svg>
  );
}

export function CheckIcon(props: IconProps) {
  return (
    <Svg
      {...props}
      fill="none"
      stroke="currentColor"
      strokeWidth="3"
      strokeLinecap="round"
      strokeLinejoin="round"
    >
      <path d="m5 12.5 4.5 4.5L19 7.5" />
    </Svg>
  );
}

export function PlayIcon(props: IconProps) {
  return (
    <Svg {...props}>
      <path d="M7 4.5v15l12.5-7.5Z" />
    </Svg>
  );
}

export function PauseIcon(props: IconProps) {
  return (
    <Svg {...props}>
      <path d="M6 4.5h4v15H6zM14 4.5h4v15h-4z" />
    </Svg>
  );
}

export function SkipIcon(props: IconProps) {
  return (
    <Svg {...props}>
      <path d="M4.5 4.5v15l10-7.5ZM15.5 4.5h4v15h-4z" />
    </Svg>
  );
}

export function ReplayIcon(props: IconProps) {
  return (
    <Svg
      {...props}
      fill="none"
      stroke="currentColor"
      strokeWidth="2.4"
      strokeLinecap="round"
      strokeLinejoin="round"
    >
      <path d="M4 12a8 8 0 1 0 2.6-5.9" />
      <path d="M4 4v5h5" />
    </Svg>
  );
}

export function EyeOffIcon(props: IconProps) {
  return (
    <Svg {...props} fill="none" stroke="currentColor" strokeWidth="2.2" strokeLinecap="round">
      <path d="M3 3l18 18" />
      <path d="M10.6 5.2A10.7 10.7 0 0 1 12 5c6 0 9.5 7 9.5 7a17 17 0 0 1-3.2 4.1M6.6 6.7C4 8.5 2.5 12 2.5 12S6 19 12 19c1.6 0 3-.4 4.3-1.1" />
    </Svg>
  );
}

/** A chevron pointing right; mirrored with `direction="previous"`. */
export function ChevronIcon({
  direction = 'next',
  ...props
}: IconProps & { readonly direction?: 'previous' | 'next' }) {
  return (
    <Svg
      {...props}
      fill="none"
      stroke="currentColor"
      strokeWidth="2.6"
      strokeLinecap="round"
      strokeLinejoin="round"
    >
      <path d={direction === 'next' ? 'm9 5 7 7-7 7' : 'm15 5-7 7 7 7'} />
    </Svg>
  );
}
