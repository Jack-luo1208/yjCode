module.exports = function f557(global, require, importDefault, importAll, module, exports, dependencyMap) {
  const obj = { enumerable: true, get() { /* body not rendered: F4592 */ } };
  Object.defineProperty(exports, "FetchError", obj);
  closure_1 = undefined;
  class FetchError extends Error {
    constructor(global) {
      obj = require;
      if (require >= undefined) {
        obj = {};
      }
      ({ cause, stack } = obj);
      tmp1 = new tmp("fetch failed: " + global, global, new.target, tmp, this);
      tmp1.cause = cause;
      tmp1.stack = stack;
      return tmp1;
    }
    static createFromError(global) {
      message = global.message;
      obj = { cause: global.cause, stack: global.stack };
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
