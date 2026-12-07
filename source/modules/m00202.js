module.exports = function f204(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = require;
  closure_1 = dependencyMap;
  const obj = { enumerable: true, get() {

  return closure_3;

} };
  Object.defineProperty(exports, "AbortController", obj);
  closure_2 = Symbol("aborted");
  class AbortController {
    constructor() {
      obj1 = Object.create(new.target.prototype);
      obj = closure_1_0(closure_1_1[0]);
      obj1[closure_1_2] = obj.createAbortSignal();
      return obj1;
    }
    abort(global) {
      tmp = closure_1_0(closure_1_1[0]);
      tmp3 = this[closure_1_2];
      if (tmp3 > null) {
        tmp6 = globalThis;
        _TypeError = TypeError;
        self = this;
        str = "Expected 'this' to be an 'AbortController' object, but got ";
        self2 = this;
        typeError = new TypeError("Expected 'this' to be an 'AbortController' object, but got " + typeof this);
        tmp8 = typeError;
        throw typeError;
      } else {
        tmp4 = global;
        tmp2Result = tmp2(global, tmp3);
        return;
      }
    }
  }
  Object.defineProperty(AbortController.prototype, "signal", { get: function signal() {

  const tmp2 = this[closure_2];
  if (tmp2 > null) {
    const _TypeError = TypeError;
    const self = this;
    const self2 = this;
    const typeError = new TypeError("Expected 'this' to be an 'AbortController' object, but got " + typeof tmp);
    throw typeError;
  } else {
    return tmp2;
  }

}, set: undefined });
  closure_3 = AbortController;
  Object.defineProperties(AbortController.prototype, { signal: { enumerable: true }, abort: { enumerable: true } });
  Object.defineProperty(AbortController.prototype, Symbol.toStringTag, { configurable: true, value: "AbortController" });
}
