'use client';

import { useState } from 'react';
import useSWR from 'swr';
import { usersApi } from '@/api/users';
import { matchesApi } from '@/api/matches';
import { compatibilityApi } from '@/api/compatibility';
import { UserCard } from '@/features/users/components/UserCard';
import { CreateUserForm } from '@/features/users/components/CreateUserForm';
import { MatchCard } from '@/features/matches/components/MatchCard';
import { CompatibilityBreakdown } from '@/features/compatibility/components/CompatibilityBreakdown';
import type { User } from '@/shared/types/api';
import type { CompatibilityResponse } from '@/shared/types/api';

export default function HomePage() {
  const [selectedUserId, setSelectedUserId] = useState<number | null>(null);
  const [compatibilityPair, setCompatibilityPair] = useState<{
    userA: number;
    userB: number;
    data: CompatibilityResponse;
    userAName: string;
    userBName: string;
  } | null>(null);

  const { data: users = [], mutate: refreshUsers } = useSWR('users', usersApi.list);
  const { data: matches = [] } = useSWR(
    selectedUserId ? [`matches`, selectedUserId] : null,
    () => (selectedUserId ? matchesApi.getMatches(selectedUserId, 20, 0) : [])
  );

  async function handleCreateUser(data: { displayName: string; email: string }) {
    await usersApi.create(data);
    refreshUsers();
  }

  async function handleViewCompatibility(userBId: number) {
    if (!selectedUserId) return;
    const data = await compatibilityApi.get(selectedUserId, userBId, true);
    const userA = users.find((u) => u.id === selectedUserId);
    const userB = users.find((u) => u.id === userBId);
    setCompatibilityPair({
      userA: selectedUserId,
      userB: userBId,
      data,
      userAName: userA?.displayName ?? 'User A',
      userBName: userB?.displayName ?? 'User B',
    });
  }

  return (
    <div className="space-y-8">
      <section>
        <h1 className="mb-4 text-2xl font-bold text-gray-900">Matchmaking Demo</h1>
        <p className="text-gray-600">
          Create users, select one to view matches, and explore compatibility scores.
        </p>
      </section>

      <section>
        <h2 className="mb-3 text-lg font-semibold">Create user</h2>
        <div className="max-w-sm">
          <CreateUserForm onSubmit={handleCreateUser} onSuccess={refreshUsers} />
        </div>
      </section>

      <section>
        <h2 className="mb-3 text-lg font-semibold">Users</h2>
        <p className="mb-2 text-sm text-gray-500">Select a user to see their matches.</p>
        <div className="grid gap-3 sm:grid-cols-2 lg:grid-cols-3">
          {users.map((user) => (
            <UserCard
              key={user.id}
              user={user}
              selected={selectedUserId === user.id}
              onSelect={() => setSelectedUserId(selectedUserId === user.id ? null : user.id)}
            />
          ))}
        </div>
        {users.length === 0 && (
          <p className="rounded-lg border border-dashed border-gray-300 bg-gray-50 p-6 text-center text-gray-500">
            No users yet. Create one above.
          </p>
        )}
      </section>

      {selectedUserId && (
        <section>
          <h2 className="mb-3 text-lg font-semibold">Matches</h2>
          <div className="space-y-3">
            {matches.map((match) => (
              <MatchCard
                key={match.id}
                match={match}
                onViewCompatibility={handleViewCompatibility}
              />
            ))}
          </div>
          {matches.length === 0 && (
            <p className="rounded-lg border border-dashed border-gray-300 bg-gray-50 p-6 text-center text-gray-500">
              No other users to match with.
            </p>
          )}
        </section>
      )}

      {compatibilityPair && (
        <section>
          <h2 className="mb-3 text-lg font-semibold">Compatibility details</h2>
          <CompatibilityBreakdown
            data={compatibilityPair.data}
            userAName={compatibilityPair.userAName}
            userBName={compatibilityPair.userBName}
          />
          <button
            type="button"
            onClick={() => setCompatibilityPair(null)}
            className="mt-2 text-sm text-gray-500 underline hover:text-gray-700"
          >
            Close
          </button>
        </section>
      )}
    </div>
  );
}
