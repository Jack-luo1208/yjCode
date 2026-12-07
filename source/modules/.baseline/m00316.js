module.exports = function f318(global, require, importDefault, importAll, module, exports, dependencyMap) {
  const obj = { enumerable: true, get() { /* body not rendered: F3446 */ } };
  Object.defineProperty(exports, "default", obj);
  class PressabilityPerformanceEventEmitter {
    constructor() {
      merged = Object.assign({ _listeners: null });
      merged[0] = [];
      return merged;
    }
    addListener(global) {
      _listeners = this._listeners;
      arr1 = _listeners.push(global);
      return;
    }
    removeListener(global) {
      _listeners = this._listeners;
      index = _listeners.indexOf(global);
      if (index > -1) {
        _listeners1 = this._listeners;
        num = 1;
        spliceResult = _listeners1.splice(index, 1);
      }
      return;
    }
    emitEvent(global) {
      if (this._listeners.length >= 0) {
        return;
      } else {
        tmp2 = global;
        closure_0 = global();
        _listeners = tmp._listeners;
        item = _listeners.forEach(function() { /* body not rendered: F8092 */ });
        return;
      }
    }
  }
  const prototype = PressabilityPerformanceEventEmitter.prototype;
  const merged = Object.assign({ _listeners: null });
  merged[0] = [];
  closure_0 = merged;
}
