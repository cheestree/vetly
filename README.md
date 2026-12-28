# 🐈 Vetly

An all-in-one veterinarian clinic manager — built as the Final Project for a BSc at Instituto Superior de Engenharia de Lisboa (Summer Semester 2024/2025).

Vetly connects pet owners and clinics through a single platform: pet health records, inventory management, care guides, and emergency clinic lookup via Google Maps.

## Technologies

| Layer | Stack |
|---|---|
| Frontend | Expo (React Native + TypeScript) |
| Backend | Spring MVC (Kotlin) |
| Database | PostgreSQL, Firebase Firestore, Firebase Storage |
| Auth & Messaging | Firebase Authentication |
| Infrastructure | Docker or Podman with Compose |

## Local development

Run from the root of the repo:

```bash
docker compose -f src/docker-compose.local.yaml up --build
```

Open [Vetly](http://localhost:8081) and sign in with `alice@example.com` and
`vetly-local`. This account is created in the Firebase Auth emulator and linked
to the sample vet and admin in PostgreSQL. Uploaded files stay in a local Docker
volume. PostgreSQL loads the schema and sample data when its volume is first
created. Redis starts alongside it.

The local stack uses its own Docker volumes and exposes the app, API, and
emulator on loopback. Docker is the only prerequisite for this setup. No Firebase
project, account key, or client config file is needed.

## Setup with a Firebase project

### Prerequisites

- [Docker](https://docs.docker.com/get-docker/) with Docker Compose, or [Podman](https://podman.io/) with a Compose provider such as `podman-compose`
- [Node.js](https://nodejs.org/) (latest LTS)
- [Git](https://git-scm.com/)
- A Firebase project with a service account JSON (Project Settings → Service accounts → Generate new private key)

> **Optional:** [Expo Go](https://expo.dev/client) on a physical device for mobile development. Android Studio and Xcode are only needed for native builds.

### Configuration

### 1. Clone the repository

```bash
git clone https://github.com/cheestree/Vetly
cd vetly
```

### 2. Configure environment variables

Create `src/.env`:

```env
# Spring
SPRING_PROFILES_ACTIVE=dev
JAVA_OPTS=-Xmx512m
CORS_ALLOWED_ORIGINS=http://localhost:8081
BUCKET_NAME=<your-firestore-bucket-name>

# PostgreSQL
POSTGRES_DB=postgres
POSTGRES_USER=postgres
POSTGRES_PASSWORD=postgres
POSTGRES_HOST=database
POSTGRES_PORT=5432

# Ports
DB_HOST_PORT=4343
WEB_HOST_PORT=8080
CLIENT_HOST_PORT=8081
PORT=8080
```

Create `src/client/.env`:

```env
EXPO_PUBLIC_API_URL=http://<your-lan-ip>:8080/api
```

### 3. Place Firebase config files

| File | Location |
|---|---|
| Backend service account (`serviceAccount.json`) | `src/server/src/main/resources/` |
| Frontend Firebase config (`firebaseConfig.json`) | `src/client/` |
| Android config (`google-services.json`) | `src/client/` |
| iOS config (`GoogleService-Info.plist`) *(optional)* | `src/client/` |

`firebaseConfig.json` must include a `webClientId` field. Find it in Google Cloud Console → Credentials → OAuth 2.0 Client IDs (type: Web application).

```json
{
  "apiKey": "...",
  "authDomain": "...",
  "projectId": "...",
  "storageBucket": "...",
  "messagingSenderId": "...",
  "appId": "...",
  "measurementId": "...",
  "webClientId": "..."
}
```

## 🚀 Running

### Full stack (recommended)

```bash
cd src
docker compose up --build
```

With Podman, use the same file and services.

```bash
cd src
podman compose up --build
```

`podman compose` uses an external Compose provider. Install `podman-compose` or
another supported provider first. To select `podman-compose` explicitly, set
`PODMAN_COMPOSE_PROVIDER=podman-compose` in your shell. Rootless Podman can run
this stack without a Docker daemon.

The Compose file labels bind mounts for SELinux. On SELinux systems, `z` shares
the label for the source and SQL files, while `Z` gives the service account file
a private container label. These options can change labels on the host. Use a
working copy whose labels you can change. If a mount fails, check the file
permissions and SELinux audit log.

The client dependencies live in a named volume so the source mount does not hide
them. After changing `package-lock.json`, run `docker compose run --rm client npm ci`
or `podman compose run --rm client npm ci` from `src` to refresh that volume.

- **Web:** `http://localhost:8081` (or as shown in the Expo terminal)
- **API:** `http://localhost:8080`
- **Mobile:** Scan the QR code in the Expo terminal with Expo Go

> **Physical device:** Set `EXPO_PUBLIC_API_URL` to your machine's LAN IP, not `localhost`. If the device is on a different network, use [ngrok](https://ngrok.com/): `ngrok http 8080`.

### Backend only

```bash
cd src && docker compose up database web
```

### Frontend only

```bash
cd src && docker compose up client
```

### Database only

```bash
cd src && docker compose up database
```

> A default admin account is available at `admin@gmail.com` / `adminadmin`.

## Development Workflow

**Backend changes** — restart the service:
```bash
cd src && docker compose restart web
```

**Frontend changes** — hot reload is automatic. Restart only when changing env vars or native code:
```bash
npm run start
```

**Database schema changes** — ⚠️ this destroys all data:
```bash
cd src
docker compose down -v
docker compose up database web
```

The same commands work with `podman compose` in place of `docker compose`.

## Developers

- [Daniel Carvalho](https://github.com/cheestree)

## Supervisors

- [Diego Passos](https://github.com/diegogpassos)

## License

[GPL-3.0](LICENSE)
