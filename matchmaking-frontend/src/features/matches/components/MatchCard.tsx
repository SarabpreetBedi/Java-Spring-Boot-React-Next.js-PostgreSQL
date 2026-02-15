'use client';

import type { UserMatchSummary } from '@/shared/types/api';

interface MatchCardProps {
  match: UserMatchSummary;
  onViewCompatibility?: (userId: number) => void;
}

export function MatchCard({ match, onViewCompatibility }: MatchCardProps) {
  const scorePercent = Math.round(match.compatibilityScore * 100);

  return (
    <article className="flex items-center justify-between rounded-lg border border-gray-200 p-4">
      <div className="flex items-center gap-3">
        {match.photoUrl ? (
          <img
            src={match.photoUrl}
            alt={match.displayName}
            className="h-14 w-14 rounded-full object-cover"
          />
        ) : (
          <div className="flex h-14 w-14 items-center justify-center rounded-full bg-gray-200 text-xl text-gray-600">
            {match.displayName.charAt(0)}
          </div>
        )}
        <div>
          <p className="font-medium">{match.displayName}</p>
          <div className="flex items-center gap-2">
            <span
              className={`inline-block rounded-full px-2 py-0.5 text-sm font-medium ${
                scorePercent >= 70 ? 'bg-green-100 text-green-800' : 'bg-gray-100 text-gray-800'
              }`}
            >
              {scorePercent}% match
            </span>
          </div>
        </div>
      </div>
      {onViewCompatibility && (
        <button
          type="button"
          onClick={() => onViewCompatibility(match.id)}
          className="rounded-md bg-gray-100 px-3 py-1.5 text-sm hover:bg-gray-200"
        >
          Details
        </button>
      )}
    </article>
  );
}
