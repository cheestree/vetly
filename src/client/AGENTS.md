# AGENTS.md

Expo + React Native, TypeScript. Check the SDK version in `package.json` and use the docs for that version.

## Commands
From `src/client`, run `npx tsc --noEmit` and `npm run lint`. When client tests exist, run `npm test -- --watchAll=false` for a one-off check.
After dependency changes: `npx expo-doctor`.

## Rules
- Install packages with `npx expo install`.
- Do not edit `ios/` or `android/`. Use config plugins.
- Keep Expo Router route files thin. Put API calls in `api/`, feature UI in `components/<feature>/`, and reusable logic in `hooks/`. Use Expo Router for routes and links. Keep direct React Navigation imports scoped to navigation components that need them, such as the custom drawer.
- Reuse `hooks/useResource.tsx` for screen resource loading and the Axios client in `lib/axios.ts` for backend requests.
- No `any`. Validate external data at the boundary.
- Use `useCallback` where a hook depends on a stable callback, such as a `useResource` fetcher. Use `useMemo` where a stable value is needed or profiling shows a benefit.
- Handle loading, empty, error and offline states.
- Use `react-native-safe-area-context` for safe areas, `components/basic/SafeImage.tsx` for remote images with a fallback, and virtualised lists for long lists.
- Interactive elements have accessibility labels and roles.

## Screens and components
- Before creating a component, search for an existing one to reuse or extend.
- A screen composes components and handles data states. Components receive data through props and do not fetch it.
- Shared primitives go in `components/basic`. Feature components stay in `components/<feature>/`.
- Extract a component when it is reused or has its own state, not just to shorten a file.
- Prefer composition (`children`, variants) over many boolean props.
- Colours, spacing and typography come from theme tokens. No hard-coded values.
- Support dark mode, large text, safe areas and the keyboard covering inputs.
- If there is no design for a new screen, follow the closest existing one and state your assumptions.

## Security
- `EXPO_PUBLIC_*` values are public. No secrets in the app.
- Let Firebase Auth manage session persistence through `lib/firebase.ts`. Get ID tokens through Firebase Auth as needed, as in `lib/axios.ts`, and avoid storing separate token copies.

## Tests
- Use Jest with the `jest-expo` preset. Test observable behaviour.
