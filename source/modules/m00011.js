module.exports = function f13(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let defineProperty;
  try {
    const _Object = Object;
    defineProperty = Object.defineProperty;
  } catch (e) {
    defineProperty(exports, "__esModule", { value: true });
    const _Object2 = Object;
    const obj = { enumerable: true, get: null };
    obj.get = function get() {

  return closure_2;

};
    Object.defineProperty(exports, "setPlatformObject", obj);
    exports.isPlatformObject = function isPlatformObject() {
  var arg0;

  return closure_0 in arg0;

};
    exports.getPlatformObjectClone = function getPlatformObjectClone() {
  var arg0;

  return arg0[closure_1];

};
    const _Symbol = Symbol;
    closure_0 = Symbol("isPlatformObject");
    const _Symbol2 = Symbol;
    closure_1 = Symbol("clonePlatformObject");
    closure_2 = function setPlatformObject() {
  var arg0, arg1;

  if (typeof arg0 === "function") {
    arg0.prototype[closure_0] = true;
    if (arg1) {
      arg0.prototype[closure_1] = arg1.clone;
    }
  } else {
    arg0[closure_0] = true;
    if (arg1) {
      arg0[closure_1] = arg1.clone;
    }
  }

};
  }
}
