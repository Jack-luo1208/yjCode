function f300(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  const obj = { enumerable: true, get() { /* body not rendered: F3290 */ } };
  Object.defineProperty(arg5, "CodedError", obj);
  class CodedError extends Error {
    constructor(arg0, arg1) {
      tmp1 = new tmp(arg1, new.target);
      tmp1.code = arg0;
      return tmp1;
    }
  }
  closure_1 = CodedError;
  closure_0 = CodedError;
}
