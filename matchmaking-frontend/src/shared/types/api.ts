/**
 * Shared API types matching backend DTOs
 */

export interface User {
  id: number;
  email: string;
  displayName: string;
  photoUrl?: string | null;
  createdAt?: string;
  updatedAt?: string;
}

export interface UserMatchSummary {
  id: number;
  displayName: string;
  photoUrl?: string | null;
  compatibilityScore: number;
}

export interface CompatibilityResponse {
  userAId: number;
  userBId: number;
  overallScore: number;
  breakdown?: Record<string, number>;
}

export interface CreateUserRequest {
  email: string;
  displayName: string;
  photoUrl?: string;
}
