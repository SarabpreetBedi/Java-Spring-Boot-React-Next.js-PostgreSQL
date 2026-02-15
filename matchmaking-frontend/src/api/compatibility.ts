import { apiFetch } from './client';
import type { CompatibilityResponse } from '@/shared/types/api';

export const compatibilityApi = {
  get: (userA: number, userB: number, includeBreakdown = false) =>
    apiFetch<CompatibilityResponse>(
      `/api/compatibility?userA=${userA}&userB=${userB}&includeBreakdown=${includeBreakdown}`
    ),
};
