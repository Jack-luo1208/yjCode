function throwMissingRoutingQueue() {
  const error = new Error("Attempted to navigate from a component rendered outside the Expo Router root. Render the component inside `ExpoRoot`. If this happened inside `ExpoRoot`, please report a bug at https://github.com/expo/expo/issues.");
  throw error;
}
