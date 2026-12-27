const fs = require("node:fs");
const path = require("node:path");

module.exports = ({ config }) => {
  const local = process.env.EXPO_PUBLIC_LOCAL_FIREBASE === "1";
  const configPath = path.join(__dirname, "firebaseConfig.json");
  if (!local) {
    const firebase = fs.existsSync(configPath)
      ? JSON.parse(fs.readFileSync(configPath, "utf8"))
      : undefined;
    return { ...config, extra: { ...config.extra, firebase } };
  }

  const ios = { ...config.ios };
  const android = { ...config.android };
  delete ios.googleServicesFile;
  delete android.googleServicesFile;

  const cloudPlugins = new Set([
    "@react-native-firebase/app",
    "@react-native-firebase/auth",
    "@react-native-google-signin/google-signin",
  ]);
  return {
    ...config,
    ios,
    android,
    plugins: config.plugins.filter(
      (plugin) => !cloudPlugins.has(Array.isArray(plugin) ? plugin[0] : plugin),
    ),
  };
};
