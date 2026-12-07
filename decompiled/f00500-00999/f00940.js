function f940(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  const obj = {};
  Object.defineProperty(obj, "MetroServerError", { get: function MetroServerError() { /* body not rendered: F6438 */ }, set: undefined });
  Object.defineProperty(obj, "NetworkError", { get: function NetworkError() { /* body not rendered: F6439 */ }, set: undefined });
  Object.defineProperty(obj, "ReactServerError", { get: function ReactServerError() { /* body not rendered: F6440 */ }, set: undefined });
  for (const key10017 in obj) {
    let tmp2 = key10017;
    let _Object = Object;
    let obj1 = { enumerable: true, get: null };
    let _Object2 = Object;
    obj1.get = Object.getOwnPropertyDescriptor(obj, key10017).get;
    let definePropertyResult1 = defineProperty(arg5, key10017, obj1);
    continue;
  }
  class MetroServerError extends Error {
    constructor(arg0, arg1) {
      tmp1 = new tmp(arg0.message, tmp3, tmp2, arg0);
      tmp1.code = "METRO_SERVER_ERROR";
      tmp1.url = arg1;
      tmp1.name = "MetroServerError";
      for (const key10014 in arg0) {
        tmp5 = key10014;
        tmp1[key10014] = arg0[key10014];
        continue;
      }
      return tmp1;
    }
  }
  closure_3 = MetroServerError;
  closure_0 = MetroServerError;
  class ReactServerError extends Error {
    constructor(arg0, arg1, arg2, arg3) {
      tmp1 = new tmp(arg0, new.target);
      tmp1.code = "REACT_SERVER_ERROR";
      tmp1.url = arg1;
      tmp1.statusCode = arg2;
      tmp1.headers = arg3;
      tmp1.name = "ReactServerError";
      return tmp1;
    }
  }
  closure_4 = ReactServerError;
  closure_1 = ReactServerError;
  class NetworkError extends Error {
    constructor(arg0, arg1) {
      tmp1 = new tmp(arg0, new.target);
      tmp1.code = "NETWORK_ERROR";
      tmp1.url = arg1;
      tmp1.name = "NetworkError";
      return tmp1;
    }
  }
  closure_5 = NetworkError;
  closure_2 = NetworkError;
}
