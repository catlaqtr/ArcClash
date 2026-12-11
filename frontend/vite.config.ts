import react from '@vitejs/plugin-react';
import { defineConfig, type Plugin } from 'vite';

/**
 * Local development only (ADR-0002): the backend runs on localhost:8081 and the browser talks to
 * it through this server's /api proxy, so the backend needs no CORS configuration.
 */
const API_TARGET = process.env['ARCCLASH_API_TARGET'] ?? 'http://localhost:8081';

/**
 * A strict Content Security Policy for the production build and `vite preview`. Scripts, styles,
 * fonts and API calls come only from this origin; nothing inline, no third-party hosts. React and
 * Motion set styles through the CSSOM, which `style-src 'self'` allows. The dev server cannot use
 * it because the React plugin injects an inline refresh preamble.
 */
const CSP_DIRECTIVES = [
  "default-src 'self'",
  "script-src 'self'",
  "style-src 'self'",
  "img-src 'self'",
  "font-src 'self'",
  "connect-src 'self'",
  "object-src 'none'",
  "base-uri 'none'",
  "form-action 'none'",
];

const SECURITY_HEADERS = {
  'Content-Security-Policy': [...CSP_DIRECTIVES, "frame-ancestors 'none'"].join('; '),
  'X-Content-Type-Options': 'nosniff',
  'Referrer-Policy': 'no-referrer',
  'Cross-Origin-Opener-Policy': 'same-origin',
};

/** Adds the policy as a meta tag to the built index.html (frame-ancestors only works as a header). */
function contentSecurityPolicy(): Plugin {
  return {
    name: 'arcclash-csp',
    apply: 'build',
    transformIndexHtml: {
      order: 'post',
      handler: () => [
        {
          tag: 'meta',
          attrs: { 'http-equiv': 'Content-Security-Policy', content: CSP_DIRECTIVES.join('; ') },
          injectTo: 'head-prepend',
        },
      ],
    },
  };
}

const proxy = { '/api': { target: API_TARGET, changeOrigin: false } };

export default defineConfig({
  plugins: [react(), contentSecurityPolicy()],
  server: { host: 'localhost', port: 5173, strictPort: true, proxy },
  preview: { host: 'localhost', port: 4173, strictPort: true, proxy, headers: SECURITY_HEADERS },
  build: {
    // No data: URIs, so the policy needs no data: source.
    assetsInlineLimit: 0,
    sourcemap: false,
    rolldownOptions: {
      output: {
        // Libraries in their own chunks: they change only with dependency updates, so browsers
        // keep them cached across app releases, and every chunk stays under the size warning.
        codeSplitting: {
          groups: [
            {
              name: 'react',
              test: /[\\/]node_modules[\\/](react|react-dom|react-router|scheduler)[\\/]/,
              priority: 2,
            },
            { name: 'vendor', test: /[\\/]node_modules[\\/]/, priority: 1 },
          ],
        },
      },
    },
  },
});
