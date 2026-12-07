module.exports = function f121(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp4;
  const obj = { enumerable: true, get() { /* body not rendered: F1929 */ } };
  Object.defineProperty(exports, "default", obj);
  const _module = require(32);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  const _default = tmp4.default;
  class CustomEvent extends _default {
    constructor(global, require) {
      tmp1 = new tmp(global, require, new.target, require);
      detail = undefined;
      if (require != null) {
        detail = require.detail;
      }
      tmp1._detail = detail;
      return tmp1;
    }
  }
  Object.defineProperty(CustomEvent.prototype, "detail", { get: function detail() { /* body not rendered: F1931 */ }, set: undefined });
  closure_1 = CustomEvent;
  closure_0 = CustomEvent;
}
