function f3281(arg0) {
  try {
    closure_0 = arg0;
  } catch (e) {
    let hasOwnPropertyResult;
    const _Object = Object;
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
      obj.get = function get() { /* body not rendered: F8058 */ };
      Object.defineProperty(tmp4, arg0, obj);
    }
  }
}
