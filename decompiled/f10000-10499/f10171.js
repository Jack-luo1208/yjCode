function from(arg0) {
  let obj1;
  let tmp = typeof arg0 === "object";
  if (typeof arg0 === "object") {
    tmp = null !== arg0;
  }
  if (!tmp) {
    tmp = typeof arg0 === "function";
  }
  if (tmp) {
    if (undefined < arg0.getReader) {
      closure_129_0 = arg0.getReader();
      closure_129_1 = undefined;
      const _Object = Object;
      const obj = Object.create(closure_93.prototype);
      obj._state = "readable";
      obj._reader = undefined;
      obj._storedError = undefined;
      obj._disturbed = false;
      const _Object2 = Object;
      closure_91(obj, _Object2.create(closure_85.prototype), closure_0, function n() { /* body not rendered: F11045 */ }, function a() { /* body not rendered: F11046 */ }, 0, function re() { /* body not rendered: F10083 */ });
      closure_129_1 = obj;
      obj1 = obj;
    }
    return obj1;
  }
  closure_1 = closure_36(arg0, "async");
  obj1 = Object.create(closure_93.prototype);
  obj1._state = "readable";
  obj1._reader = undefined;
  obj1._storedError = undefined;
  obj1._disturbed = false;
  closure_91(obj1, Object.create(closure_85.prototype), closure_0, function a() { /* body not rendered: F11047 */ }, function i() { /* body not rendered: F11048 */ }, 0, function re() { /* body not rendered: F10083 */ });
  closure_0 = obj1;
}
