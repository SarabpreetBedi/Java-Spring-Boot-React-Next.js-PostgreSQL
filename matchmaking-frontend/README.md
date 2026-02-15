# Matchmaking Frontend

Next.js 14 + React + TypeScript frontend for the matchmaking backend.

## Package Structure (Feature-based)

```
src/
├── api/                    # API client layer (backend integration)
│   ├── client.ts           # Base fetch wrapper
│   ├── users.ts
│   ├── matches.ts
│   └── compatibility.ts
├── features/               # Feature modules (domain-driven)
│   ├── users/
│   │   └── components/
│   │       ├── UserCard.tsx
│   │       └── CreateUserForm.tsx
│   ├── matches/
│   │   └── components/
│   │       └── MatchCard.tsx
│   └── compatibility/
│       └── components/
│           └── CompatibilityBreakdown.tsx
├── shared/                 # Shared cross-cutting concerns
│   ├── components/         # Reusable UI (Layout, etc.)
│   └── types/              # Shared TypeScript types
└── app/                    # Next.js App Router
    ├── layout.tsx
    ├── page.tsx
    └── globals.css
```

### Organization Principles

| Layer      | Purpose                    |
|-----------|----------------------------|
| `api/`    | Backend calls, single source of truth |
| `features/` | Domain-specific UI components |
| `shared/` | Reusable components, types, hooks |
| `app/`    | Routes, layouts, pages     |

## Testing Approach

### Unit Tests
- **Target**: Components, API client, hooks
- **Tools**: Jest, React Testing Library
- **Location**: `*.test.tsx` / `*.test.ts` next to source

### Coverage Strategy
- **Target**: 50%+ for branches, functions, lines, statements
- **Exclude**: `app/` (pages), `*.d.ts`
- **Run**: `npm run test:coverage`

### Running Tests

```bash
npm install
npm test              # Run tests
npm run test:watch    # Watch mode
npm run test:coverage # With coverage report
```

## Development

```bash
npm install
npm run dev
```

Runs at [http://localhost:3000](http://localhost:3000). Ensure the backend is running at `http://localhost:8080` (or set `NEXT_PUBLIC_API_URL`).
