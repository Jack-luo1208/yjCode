function f573(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  exports.fetchAsync = function fetchAsync() { /* body not rendered: F4649 */ };
  closure_0 = require(dependencyMap[0]);
  class LoadBundleFromServerError extends Error {
    constructor(arg0, arg1, arg2, arg3) {
      tmp1 = new tmp(global, importAll, new.target);
      tmp1.name = "LoadBundleFromServerError";
      tmp1.url = require;
      tmp1.isTimeout = importDefault;
      return tmp1;
    }
  }
  closure_2 = LoadBundleFromServerError;
  class LoadBundleFromServerRequestError extends LoadBundleFromServerError {
    constructor() {
      merged = Object.assign(this, new.target);
      merged.name = "LoadBundleFromServerRequestError";
      return merged;
    }
  }
  closure_3 = LoadBundleFromServerRequestError;
  closure_1 = LoadBundleFromServerRequestError;
}
