function f572(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  const obj = { enumerable: true, get() { /* body not rendered: F4647 */ } };
  Object.defineProperty(arg5, "MetroServerError", obj);
  class MetroServerError extends Error {
    constructor(arg0, arg1) {
      tmp1 = new tmp(arg0.message, tmp3, tmp2, arg0);
      tmp1.code = "METRO_SERVER_ERROR";
      tmp1.name = "MetroServerError";
      tmp1.url = arg1;
      for (const key10014 in arg0) {
        tmp5 = key10014;
        tmp1[key10014] = arg0[key10014];
        continue;
      }
      return tmp1;
    }
  }
  closure_1 = MetroServerError;
  closure_0 = MetroServerError;
}
