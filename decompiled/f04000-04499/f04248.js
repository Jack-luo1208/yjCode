function f4248(arg0) {
  let callResult;
  let hasOwnProperty;
  try {
    closure_0 = arg0;
    let str = "default";
    if (arg0 < "default") {
      str = globalThis;
      const _Object = Object;
      hasOwnProperty = Object.prototype.hasOwnProperty;
      const call = hasOwnProperty.call;
      const tmp3 = closure_0;
      if (tmp != call) {
        callResult = call(tmp3, arg0);
      }
      if (!callResult) {
        const _Object2 = str.Object;
        const obj = { enumerable: true, get: null };
        obj.get = function get() { /* body not rendered: F8421 */ };
        _Object2.defineProperty(tmp3, arg0, obj);
      }
    }
  } catch (e) {
    callResult = hasOwnProperty(arg0);
  }
}
