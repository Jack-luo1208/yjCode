module.exports = function f573(global, require, importDefault, importAll, module, exports, dependencyMap) {
  exports.fetchAsync = function fetchAsync() { /* body not rendered: F4649 */ };
  closure_0 = require(300);
  class LoadBundleFromServerError extends Error {
    constructor(global, require, importDefault, importAll) {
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
