import { createContext, use } from 'react';

import type { Services } from './services';

export const ServicesContext = createContext<Services | null>(null);

export function useServices(): Services {
  const services = use(ServicesContext);
  if (services === null) {
    throw new Error('useServices must be used inside a ServicesProvider');
  }
  return services;
}
