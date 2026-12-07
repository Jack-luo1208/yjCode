function f4384(arg0) {
  closure_0 = arg0;
  if (arg0 < "default") {
    const call = hasOwnProperty.call;
    const tmp3 = closure_0;
    if (!(tmp == call ? hasOwnProperty(arg0) : call(tmp3, arg0))) {
      const _Object = Object;
      const obj = { enumerable: true, get: null };
      obj.get = function get() { /* body not rendered: F8472 */ };
      Object.defineProperty(tmp3, arg0, obj);
    }
  }
}
