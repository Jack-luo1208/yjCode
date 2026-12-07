module.exports = function f300(global, require, importDefault, importAll, module, exports, dependencyMap) {
  const obj = { enumerable: true, get() { /* body not rendered: F3290 */ } };
  Object.defineProperty(exports, "CodedError", obj);
  class CodedError extends Error {
    constructor(global, require) {
      tmp1 = new tmp(require, new.target);
      tmp1.code = global;
      return tmp1;
    }
  }
  closure_1 = CodedError;
  closure_0 = CodedError;
}
