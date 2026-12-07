module.exports = function f572(global, require, importDefault, importAll, module, exports, dependencyMap) {
  const obj = { enumerable: true, get() { /* body not rendered: F4647 */ } };
  Object.defineProperty(exports, "MetroServerError", obj);
  class MetroServerError extends Error {
    constructor(global, require) {
      tmp1 = new tmp(global.message, tmp3, tmp2, global);
      tmp1.code = "METRO_SERVER_ERROR";
      tmp1.name = "MetroServerError";
      tmp1.url = require;
      for (const key10014 in global) {
        tmp5 = key10014;
        tmp1[key10014] = global[key10014];
        continue;
      }
      return tmp1;
    }
  }
  closure_1 = MetroServerError;
  closure_0 = MetroServerError;
}
