function f192(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  closure_0 = arg0;
  const fn = function() { /* body not rendered: F2737 */ };
  if (typeof arg5 === "object") {
    if (typeof arg4 !== "undefined") {
      fn(arg5);
    }
  }
  if (typeof globalThis.define === "function") {
    const define2 = globalThis.define;
    if (globalThis.define.amd) {
      globalThis.define(["exports"], fn);
    }
  }
  const obj = {};
  this.WHATWGFetch = obj;
  fn(obj);
}
