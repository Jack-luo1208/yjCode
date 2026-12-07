module.exports = function f177(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp4;
  const obj = { enumerable: true, get() { /* body not rendered: F2669 */ } };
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
  class ProgressEvent extends _default {
    constructor(global, require) {
      tmp1 = new tmp(global, require, tmp3, this, tmp2);
      lengthComputable = undefined;
      _Boolean = Boolean;
      if (require != null) {
        lengthComputable = require.lengthComputable;
      }
      tmp1._lengthComputable = _Boolean(lengthComputable);
      loaded = undefined;
      _Number = Number;
      if (require != null) {
        loaded = require.loaded;
      }
      tmp7 = _Number(loaded) || 0;
      tmp1._loaded = tmp7;
      total = undefined;
      _Number2 = Number;
      if (require != null) {
        total = require.total;
      }
      tmp9 = _Number2(total) || 0;
      tmp1._total = tmp9;
      return tmp1;
    }
  }
  const prototype = ProgressEvent.prototype;
  Object.defineProperty(prototype, "lengthComputable", { get: function lengthComputable() { /* body not rendered: F2671 */ }, set: undefined });
  Object.defineProperty(prototype, "loaded", { get: function loaded() { /* body not rendered: F2672 */ }, set: undefined });
  Object.defineProperty(prototype, "total", { get: function total() { /* body not rendered: F2673 */ }, set: undefined });
  closure_1 = ProgressEvent;
  closure_0 = ProgressEvent;
}
