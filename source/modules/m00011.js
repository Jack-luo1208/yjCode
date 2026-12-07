module.exports = function f13(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let defineProperty;
  try {
    const _Object = Object;
    defineProperty = Object.defineProperty;
  } catch (e) {
    defineProperty(exports, "__esModule", { value: true });
    const _Object2 = Object;
    const obj = { enumerable: true, get: null };
    obj.get = function get() { /* body not rendered: F1239 */ };
    Object.defineProperty(exports, "setPlatformObject", obj);
    exports.isPlatformObject = function isPlatformObject() { /* body not rendered: F1237 */ };
    exports.getPlatformObjectClone = function getPlatformObjectClone() { /* body not rendered: F1238 */ };
    const _Symbol = Symbol;
    closure_0 = Symbol("isPlatformObject");
    const _Symbol2 = Symbol;
    closure_1 = Symbol("clonePlatformObject");
    closure_2 = function setPlatformObject() { /* body not rendered: F1240 */ };
  }
}
