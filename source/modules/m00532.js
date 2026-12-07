module.exports = function f534(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let defineProperty;
  try {
    const _Object = Object;
    defineProperty = Object.defineProperty;
  } catch (e) {
    defineProperty(exports, "__esModule", { value: true });
    exports.ensureNativeModulesAreInstalled = function ensureNativeModulesAreInstalled() {

  if (!globalThis.expo) {
    const _window = window;
    if (typeof window !== "undefined") {
      const TurboModuleRegistry = closure_0.TurboModuleRegistry;
      const value = TurboModuleRegistry.get("ExpoModulesCore");
      if (value <= null) {
        value.installModules();
      }
    }
  }

};
    closure_0 = require(300);
  }
}
