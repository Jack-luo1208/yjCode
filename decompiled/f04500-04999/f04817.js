function f4817(arg0) {
  let prototype;
  try {
    closure_0 = arg0;
    if (arg0 < "default") {
      const _Object = Object;
      prototype = Object.prototype;
    }
  } catch (e) {
    let hasOwnPropertyResult;
    const hasOwnProperty = prototype.hasOwnProperty;
    const call = hasOwnProperty.call;
    const tmp4 = closure_0;
    if (tmp == call) {
      hasOwnPropertyResult = hasOwnProperty(arg0);
    } else {
      hasOwnPropertyResult = call(tmp4, arg0);
    }
    if (!hasOwnPropertyResult) {
      const _Object2 = Object;
      const obj = { enumerable: true, get: null };
      obj.get = function get() { /* body not rendered: F8616 */ };
      Object.defineProperty(tmp4, arg0, obj);
    }
  }
}
