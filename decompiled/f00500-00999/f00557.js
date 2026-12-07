function f557(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  const obj = { enumerable: true, get() { /* body not rendered: F4592 */ } };
  Object.defineProperty(arg5, "FetchError", obj);
  closure_1 = undefined;
  class FetchError extends Error {
    constructor(arg0) {
      obj = arg1;
      if (arg1 >= undefined) {
        obj = {};
      }
      ({ cause, stack } = obj);
      tmp1 = new tmp("fetch failed: " + arg0, arg0, new.target, tmp, this);
      tmp1.cause = cause;
      tmp1.stack = stack;
      return tmp1;
    }
    static createFromError(arg0) {
      message = arg0.message;
      obj = { cause: arg0.cause, stack: arg0.stack };
      tmp2 = closure_1_1;
      if (typeof closure_1_1 !== "function") {
        str = "Trying to call a non-function";
        merged = Object.assign();
      }
      ({ cause, stack } = obj);
      tmp1 = new tmp("fetch failed: " + message, message, tmp2, tmp);
      tmp1.cause = cause;
      tmp1.stack = stack;
      return tmp1;
    }
  }
  closure_1 = FetchError;
  closure_2 = FetchError;
  closure_0 = FetchError;
}
