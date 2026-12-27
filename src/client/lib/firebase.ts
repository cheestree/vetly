import ReactNativeAsyncStorage from "@react-native-async-storage/async-storage";
import { ApiPaths } from "@/api/Path";
import Constants from "expo-constants";
import { FirebaseOptions, getApp, getApps, initializeApp } from "firebase/app";
import {
  connectAuthEmulator,
  getAuth,
  getReactNativePersistence,
  initializeAuth,
} from "firebase/auth";
import { Platform } from "react-native";
type CloudConfig = FirebaseOptions & { webClientId?: string };

const local = process.env.EXPO_PUBLIC_LOCAL_FIREBASE === "1";
const cloudConfig = Constants.expoConfig?.extra?.firebase as CloudConfig | undefined;
const firebaseConfig = local
  ? { apiKey: "demo-vetly", projectId: "demo-vetly" }
  : cloudConfig;

if (!firebaseConfig) {
  throw new Error("Provide firebaseConfig.json or start the local Compose stack.");
}

const app = getApps().length ? getApp() : initializeApp(firebaseConfig);

let auth;

if (Platform.OS === "web") {
  auth = getAuth(app);
} else {
  try {
    auth = initializeAuth(app, {
      persistence: getReactNativePersistence(ReactNativeAsyncStorage),
    });
  } catch (e) {
    auth = getAuth(app);
  }
}

if (local && !auth.emulatorConfig) {
  const hostname = new URL(ApiPaths.root).hostname;
  connectAuthEmulator(auth, `http://${hostname}:9099`);
}

export default { app, auth, local, googleWebClientId: cloudConfig?.webClientId };
