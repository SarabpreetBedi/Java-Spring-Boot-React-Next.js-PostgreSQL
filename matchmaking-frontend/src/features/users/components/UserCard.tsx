'use client';

import type { User } from '@/shared/types/api';

interface UserCardProps {
  user: User;
  onSelect?: () => void;
  selected?: boolean;
}

export function UserCard({ user, onSelect, selected }: UserCardProps) {
  return (
    <article
      onClick={onSelect}
      role={onSelect ? 'button' : undefined}
      className={`rounded-lg border p-4 transition-colors ${
        selected ? 'border-blue-500 bg-blue-50' : 'border-gray-200 hover:bg-gray-50'
      } ${onSelect ? 'cursor-pointer' : ''}`}
    >
      <div className="flex items-center gap-3">
        {user.photoUrl ? (
          <img
            src={user.photoUrl}
            alt={user.displayName}
            className="h-12 w-12 rounded-full object-cover"
          />
        ) : (
          <div className="flex h-12 w-12 items-center justify-center rounded-full bg-gray-200 text-gray-600">
            {user.displayName.charAt(0)}
          </div>
        )}
        <div>
          <p className="font-medium">{user.displayName}</p>
          <p className="text-sm text-gray-500">{user.email}</p>
        </div>
      </div>
    </article>
  );
}
