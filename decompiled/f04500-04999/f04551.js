function ensureNativeModulesAreInstalled() {
  if (!globalThis.expo) {
    const _window = window;
    if (typeof window !== "undefined") {
      const TurboModuleRegistry = closure_1_0.TurboModuleRegistry;
      const value = TurboModuleRegistry.get("ExpoModulesCore");
      if (value <= null) {
        value.installModules();
      }
    }
  }
}
