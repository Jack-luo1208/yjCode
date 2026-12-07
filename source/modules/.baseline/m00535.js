module.exports = function f537(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let defineProperty;
  try {
    const _Object = Object;
    defineProperty = Object.defineProperty;
  } catch (e) {
    defineProperty(exports, "__esModule", { value: true });
    const _Object2 = Object;
    const obj = { enumerable: true, get: null };
    obj.get = function get() { /* body not rendered: F4553 */ };
    Object.defineProperty(exports, "NativeModule", obj);
    const result = require(532).ensureNativeModulesAreInstalled();
    const _globalThis = globalThis;
    closure_0 = globalThis.expo.NativeModule;
  }
}
