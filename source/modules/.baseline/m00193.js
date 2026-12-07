module.exports = function f195(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let defineProperty;
  try {
    const _Object = Object;
    defineProperty = Object.defineProperty;
  } catch (e) {
    defineProperty(exports, "__esModule", { value: true });
    const _Object2 = Object;
    const obj = { enumerable: true, get: null };
    obj.get = function get() { /* body not rendered: F2761 */ };
    Object.defineProperty(exports, "default", obj);
    const _module = require(32);
    if (!_module) {
      const obj1 = { default: null };
      obj1.default = _module;
      let tmp8 = obj1;
    } else {
      tmp8 = _module;
    }
    class CloseEvent extends _default {
      constructor(global, require) {
        tmp1 = new tmp(global, require, tmp3, this, tmp2, new.target);
        wasClean = undefined;
        _Boolean = Boolean;
        if (require != null) {
          wasClean = require.wasClean;
        }
        tmp1._wasClean = _Boolean(wasClean);
        code = undefined;
        _Number = Number;
        if (require != null) {
          code = require.code;
        }
        tmp7 = _Number(code) || 0;
        tmp1._code = tmp7;
        reason = undefined;
        if (require != null) {
          reason = require.reason;
        }
        str = "";
        if (reason != null) {
          _String = String;
          str = String(require.reason);
        }
        tmp1._reason = str;
        return tmp1;
      }
    }
    const prototype = CloseEvent.prototype;
    Object.defineProperty(prototype, "wasClean", { get: function wasClean() { /* body not rendered: F2763 */ }, set: undefined });
    Object.defineProperty(prototype, "code", { get: function code() { /* body not rendered: F2764 */ }, set: undefined });
    Object.defineProperty(prototype, "reason", { get: function reason() { /* body not rendered: F2765 */ }, set: undefined });
    closure_1 = CloseEvent;
    closure_0 = CloseEvent;
  }
}
