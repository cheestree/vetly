# AGENTS.md

Expo + React Native, TypeScript. Check the SDK version in `package.json` and use the docs for that version.

## Commands
Must pass before a task is done: `npx tsc --noEmit`, `npx expo lint`, `npm test`.
After dependency changes: `npx expo-doctor`.

## Rules
- Install packages with `npx expo install`.
- Do not edit `ios/` or `android/`. Use config plugins.
- Expo Router: route files stay thin, logic lives in feature folders. Do not import from `@react-navigation/*`.
- Server data lives in TanStack Query. Do not copy it into stores or state.
- No `any`. Validate external data at the boundary.
- React Compiler is on: no `useMemo` or `useCallback` without a measured reason.
- Handle loading, empty, error and offline states.
- Use `react-native-safe-area-context`, `expo-image` and virtualised lists.
- Interactive elements have accessibility labels and roles.

## Screens and components
- Before creating a component, search for an existing one to reuse or extend.
- A screen composes components and handles data states. Components receive data through props and do not fetch it.
- Shared primitives go in `components/ui`, feature components stay in their feature.
- Extract a component when it is reused or has its own state, not just to shorten a file.
- Prefer composition (`children`, variants) over many boolean props.
- Colours, spacing and typography come from theme tokens. No hard-coded values.
- Support dark mode, large text, safe areas and the keyboard covering inputs.
- If there is no design for a new screen, follow the closest existing one and state your assumptions.

## Security
- `EXPO_PUBLIC_*` values are public. No secrets in the app.
- Tokens go in `expo-secure-store`, never AsyncStorage.

## Tests
- Jest with React Native Testing Library. Test what the user sees, not component internals.