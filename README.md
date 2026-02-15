# Matchmaking – Full Stack Sample

Java + Spring Boot + React + Next.js + PostgreSQL full-stack reference project for multi-dimensional compatibility matchmaking.

## Screenshots

| Home | Create User | Matches |
|------|-------------|---------|
| ![Home](screenshots/home.png) | ![Create User](screenshots/create-user.png) | ![Matches](screenshots/matches.png) |

*Add your screenshots to the `screenshots/` folder: `home.png`, `create-user.png`, `matches.png`*

---

## Windows 11 Installation

### 1. Required Software

| Software | Version | Purpose | Download |
|----------|---------|---------|----------|
| **Java JDK** | 11 or 17 | Backend runtime | [Eclipse Temurin](https://adoptium.net/) or [Oracle JDK](https://www.oracle.com/java/technologies/downloads/) |
| **Node.js** | 18+ LTS | Frontend runtime & npm | [nodejs.org](https://nodejs.org/) |
| **Git** | Latest | Version control, clone repo | [git-scm.com](https://git-scm.com/download/win) |
| **Maven** | (optional) | Build backend—project includes Maven Wrapper (`mvnw.cmd`) | — |

### 2. Optional Software (Production / Full Stack)

| Software | Purpose |
|----------|---------|
| **Docker Desktop** | Run PostgreSQL, Redis in containers; run tests with Testcontainers |
| **PostgreSQL** | Production database (dev uses H2 in-memory) |
| **Visual Studio Code** / **Cursor** | Recommended IDE |

### 3. Install Steps on Windows 11

#### Step 1: Install Java JDK

1. Download JDK 11 or 17 from [Adoptium](https://adoptium.net/).
2. Run the installer (`.msi`).
3. Check installation:
   ```powershell
   java -version
   ```

#### Step 2: Install Node.js

1. Download LTS from [nodejs.org](https://nodejs.org/).
2. Run the installer; ensure "Add to PATH" is checked.
3. Restart PowerShell/Terminal, then:
   ```powershell
   node -v
   npm -v
   ```

#### Step 3: Install Git

1. Download from [git-scm.com](https://git-scm.com/download/win).
2. Run the installer with default options.
3. Verify:
   ```powershell
   git --version
   ```

#### Step 4: (Optional) Docker Desktop

1. Download from [docker.com/products/docker-desktop](https://www.docker.com/products/docker-desktop/).
2. Enable WSL 2 when prompted.
3. Restart if required.
4. Verify: `docker --version`

> **Note:** Docker is only needed for PostgreSQL/Redis in containers or Testcontainers. The dev profile uses H2 and does not require Docker.

---

## Quick Start (Windows 11)

### Clone the Repository

```powershell
git clone https://github.com/YOUR_USERNAME/matchmaking-fullstack.git
cd matchmaking-fullstack
```

### Backend

```powershell
cd matchmaking-backend
.\mvnw.cmd spring-boot:run "-Dspring-boot.run.profiles=dev"
```

- Runs at **http://localhost:8080**
- Uses H2 in-memory (no DB setup)

### Frontend (new terminal)

```powershell
cd matchmaking-frontend
npm install
npm run dev
```

- Runs at **http://localhost:3000** (or 3001, 3002 if 3000 is busy)
- Proxies `/api` to the backend

### Open the App

Visit **http://localhost:3000** and create users, view matches, and compatibility scores.

---

## GitHub Setup

### 1. Create a New Repository

1. Go to [github.com](https://github.com/) → **New repository**
2. Name: `matchmaking-fullstack` (or your choice)
3. Do **not** initialize with README (you already have one)

### 2. Push Your Code

```powershell
cd "e:\Java+Spring Boot+React+Next.js+PostgreSQL"
git init
git add .
git commit -m "Initial commit: Matchmaking full-stack project"
git branch -M main
git remote add origin https://github.com/YOUR_USERNAME/matchmaking-fullstack.git
git push -u origin main
```

### 3. Add Screenshots

1. Take screenshots of the app (home, create user, matches).
2. Save as `home.png`, `create-user.png`, `matches.png` in `screenshots/`
3. Commit and push:

   ```powershell
   git add screenshots/
   git commit -m "Add app screenshots"
   git push
   ```

---

## Architecture

```
matchmaking-backend/     # Spring Boot (Java 11, modular monolith)
matchmaking-frontend/    # Next.js 14 + React + TypeScript
screenshots/             # App screenshots for README
```

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | / | Health / info |
| GET | /api/users | List users |
| GET | /api/users/{id} | Get user |
| POST | /api/users | Create user |
| GET | /api/matches?userId=&limit=&minScore= | Get matches |
| GET | /api/compatibility?userA=&userB=&includeBreakdown= | Compatibility score |

## Testing

```powershell
# Backend
cd matchmaking-backend
.\mvnw.cmd test

# Frontend
cd matchmaking-frontend
npm test
```
