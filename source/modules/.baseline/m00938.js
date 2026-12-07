module.exports = function f940(global, require, importDefault, importAll, module, exports, dependencyMap) {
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
    let definePropertyResult1 = defineProperty(exports, key10017, obj1);
    continue;
  }
  class MetroServerError extends Error {
    constructor(global, require) {
      tmp1 = new tmp(global.message, tmp3, tmp2, global);
      tmp1.code = "METRO_SERVER_ERROR";
      tmp1.url = require;
      tmp1.name = "MetroServerError";
      for (const key10014 in global) {
        tmp5 = key10014;
        tmp1[key10014] = global[key10014];
        continue;
      }
      return tmp1;
    }
  }
  closure_3 = MetroServerError;
  closure_0 = MetroServerError;
  class ReactServerError extends Error {
    constructor(global, require, importDefault, importAll) {
      tmp1 = new tmp(global, new.target);
      tmp1.code = "REACT_SERVER_ERROR";
      tmp1.url = require;
      tmp1.statusCode = importDefault;
      tmp1.headers = importAll;
      tmp1.name = "ReactServerError";
      return tmp1;
    }
  }
  closure_4 = ReactServerError;
  closure_1 = ReactServerError;
  class NetworkError extends Error {
    constructor(global, require) {
      tmp1 = new tmp(global, new.target);
      tmp1.code = "NETWORK_ERROR";
      tmp1.url = require;
      tmp1.name = "NetworkError";
      return tmp1;
    }
  }
  closure_5 = NetworkError;
  closure_2 = NetworkError;
}
