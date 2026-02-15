import { apiFetch } from './client';
import type { User, CreateUserRequest } from '@/shared/types/api';

export const usersApi = {
  list: () => apiFetch<User[]>('/api/users'),
  getById: (id: number) => apiFetch<User>(`/api/users/${id}`),
  create: (data: CreateUserRequest) =>
    apiFetch<User>('/api/users', {
      method: 'POST',
      body: JSON.stringify(data),
    }),
};
