function f223(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  const obj = { enumerable: true, get() { /* body not rendered: F2932 */ } };
  Object.defineProperty(arg5, "default", obj);
  class HeadlessJsTaskError extends Error {
    constructor() {
      return Object.assign(this, new.target);
    }
  }
  closure_1 = HeadlessJsTaskError;
  closure_0 = HeadlessJsTaskError;
}
