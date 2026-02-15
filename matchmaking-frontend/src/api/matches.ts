import { apiFetch } from './client';
import type { UserMatchSummary } from '@/shared/types/api';

export const matchesApi = {
  getMatches: (userId: number, limit = 20, minScore = 0) =>
    apiFetch<UserMatchSummary[]>(
      `/api/matches?userId=${userId}&limit=${limit}&minScore=${minScore}`
    ),
};
