module.exports = function f223(global, require, importDefault, importAll, module, exports, dependencyMap) {
  const obj = { enumerable: true, get() { /* body not rendered: F2932 */ } };
  Object.defineProperty(exports, "default", obj);
  class HeadlessJsTaskError extends Error {
    constructor() {
      return Object.assign(this, new.target);
    }
  }
  closure_1 = HeadlessJsTaskError;
  closure_0 = HeadlessJsTaskError;
}
