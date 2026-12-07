module.exports = function f137(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp4;
  const obj = { enumerable: true, get() { /* body not rendered: F2047 */ } };
  Object.defineProperty(exports, "default", obj);
  const _module = require(133);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  const _default = tmp4.default;
  class ResponderEvent extends _default {
    constructor(global, require, importDefault, importAll, module) {
      tmp1 = new tmp(global, require, importDefault, importAll, new.target);
      tmp1._touchHistory = module;
      return tmp1;
    }
  }
  Object.defineProperty(ResponderEvent.prototype, "touchHistory", { get: function touchHistory() { /* body not rendered: F2049 */ }, set: undefined });
  closure_1 = ResponderEvent;
  closure_0 = ResponderEvent;
}
