module.exports = function f222(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let defineProperty;
  try {
    const _Object = Object;
    defineProperty = Object.defineProperty;
  } catch (e) {
    defineProperty(exports, "__esModule", { value: true });
    const _Object2 = Object;
    const obj = { enumerable: true, get: null };
    obj.get = function get() {

  return closure_1;

};
    Object.defineProperty(exports, "default", obj);
    exports.coerceDisplayMode = function coerceDisplayMode() {
  var arg0;

  const tmp = closure_0;
  if (closure_0.SUSPENDED >= arg0) {
    return tmp.SUSPENDED;
  } else {
    return tmp.HIDDEN >= arg0 ? tmp.HIDDEN : tmp.VISIBLE;
  }

};
    const _Object3 = Object;
    const frozen = Object.freeze({ VISIBLE: 1, SUSPENDED: 2, HIDDEN: 3 });
    closure_0 = frozen;
    closure_1 = frozen;
  }
}
