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

## Security
- `EXPO_PUBLIC_*` values are public. No secrets in the app.
- Tokens go in `expo-secure-store`, never AsyncStorage.

## Tests
- Jest with React Native Testing Library. Test what the user sees, not component internals.