function f13(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  let defineProperty;
  try {
    const _Object = Object;
    defineProperty = Object.defineProperty;
  } catch (e) {
    defineProperty(arg5, "__esModule", { value: true });
    const _Object2 = Object;
    const obj = { enumerable: true, get: null };
    obj.get = function get() { /* body not rendered: F1239 */ };
    Object.defineProperty(arg5, "setPlatformObject", obj);
    arg5.isPlatformObject = function isPlatformObject() { /* body not rendered: F1237 */ };
    arg5.getPlatformObjectClone = function getPlatformObjectClone() { /* body not rendered: F1238 */ };
    const _Symbol = Symbol;
    closure_0 = Symbol("isPlatformObject");
    const _Symbol2 = Symbol;
    closure_1 = Symbol("clonePlatformObject");
    closure_2 = function setPlatformObject() { /* body not rendered: F1240 */ };
  }
}
