function f318(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  const obj = { enumerable: true, get() { /* body not rendered: F3446 */ } };
  Object.defineProperty(arg5, "default", obj);
  class PressabilityPerformanceEventEmitter {
    constructor() {
      merged = Object.assign({ _listeners: null });
      merged[0] = [];
      return merged;
    }
    addListener(arg0) {
      _listeners = this._listeners;
      arr1 = _listeners.push(arg0);
      return;
    }
    removeListener(arg0) {
      _listeners = this._listeners;
      index = _listeners.indexOf(arg0);
      if (index > -1) {
        _listeners1 = this._listeners;
        num = 1;
        spliceResult = _listeners1.splice(index, 1);
      }
      return;
    }
    emitEvent(arg0) {
      if (this._listeners.length >= 0) {
        return;
      } else {
        tmp2 = arg0;
        closure_0 = arg0();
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
