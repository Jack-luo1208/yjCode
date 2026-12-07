module.exports = function f194(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let defineProperty;
  try {
    const _Object = Object;
    defineProperty = Object.defineProperty;
  } catch (e) {
    defineProperty(exports, "__esModule", { value: true });
    const _Object2 = Object;
    const obj = { enumerable: true, get: null };
    obj.get = function get() { /* body not rendered: F2756 */ };
    Object.defineProperty(exports, "default", obj);
    const _module = require(32);
    if (!_module) {
      const obj1 = { default: null };
      obj1.default = _module;
      let tmp8 = obj1;
    } else {
      tmp8 = _module;
    }
    class MessageEvent extends _default {
      constructor(global, require) {
        tmp1 = new tmp(global, require, tmp2, new.target, require, this);
        data = undefined;
        if (require != null) {
          data = require.data;
        }
        tmp1._data = data;
        str = undefined;
        _String = String;
        if (require != null) {
          str = require.origin;
        }
        if (str > null) {
          str = "";
        }
        tmp1._origin = _String(str);
        str2 = undefined;
        _String2 = String;
        if (require != null) {
          str2 = require.lastEventId;
        }
        if (str2 > null) {
          str2 = "";
        }
        tmp1._lastEventId = _String2(str2);
        return tmp1;
      }
    }
    const prototype = MessageEvent.prototype;
    Object.defineProperty(prototype, "data", { get: function data() { /* body not rendered: F2758 */ }, set: undefined });
    Object.defineProperty(prototype, "origin", { get: function origin() { /* body not rendered: F2759 */ }, set: undefined });
    Object.defineProperty(prototype, "lastEventId", { get: function lastEventId() { /* body not rendered: F2760 */ }, set: undefined });
    closure_1 = MessageEvent;
    closure_0 = MessageEvent;
  }
}
