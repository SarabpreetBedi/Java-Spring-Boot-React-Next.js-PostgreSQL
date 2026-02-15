'use client';

import type { CompatibilityResponse } from '@/shared/types/api';

interface CompatibilityBreakdownProps {
  data: CompatibilityResponse;
  userAName?: string;
  userBName?: string;
}

export function CompatibilityBreakdown({
  data,
  userAName = 'User A',
  userBName = 'User B',
}: CompatibilityBreakdownProps) {
  const scorePercent = Math.round(data.overallScore * 100);
  const breakdown = data.breakdown ?? {};

  return (
    <div className="rounded-lg border border-gray-200 bg-white p-4 shadow-sm">
      <h3 className="mb-3 font-semibold">
        Compatibility: {userAName} & {userBName}
      </h3>
      <div className="mb-4">
        <div className="flex items-center justify-between text-sm text-gray-600">
          <span>Overall score</span>
          <span className="font-medium text-gray-900">{scorePercent}%</span>
        </div>
        <div className="mt-2 h-2 w-full overflow-hidden rounded-full bg-gray-200">
          <div
            className="h-full rounded-full bg-blue-600 transition-all"
            style={{ width: `${scorePercent}%` }}
          />
        </div>
      </div>
      {Object.keys(breakdown).length > 0 && (
        <div className="space-y-2 border-t border-gray-100 pt-3">
          <p className="text-sm font-medium text-gray-700">By dimension</p>
          <ul className="space-y-1.5">
            {Object.entries(breakdown).map(([dim, val]) => (
              <li key={dim} className="flex justify-between text-sm">
                <span className="capitalize text-gray-600">{dim.toLowerCase()}</span>
                <span className="font-medium">{Math.round(val * 100)}%</span>
              </li>
            ))}
          </ul>
        </div>
      )}
    </div>
  );
}
