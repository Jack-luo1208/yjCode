module.exports = function f43(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = global;
  closure_1 = require;
  closure_2 = dependencyMap;
  closure_7 = function preprocessException() { /* body not rendered: F1574 */ };
  closure_9 = function reportException() { /* body not rendered: F1575 */ };
  closure_11 = function reactConsoleErrorHandler() { /* body not rendered: F1577 */ };
  const obj = { enumerable: true, get() { /* body not rendered: F1579 */ } };
  Object.defineProperty(exports, "default", obj);
  const obj1 = { enumerable: true, get() { /* body not rendered: F1580 */ } };
  Object.defineProperty(exports, "SyntheticError", obj1);
  class SyntheticError extends Error {
    constructor() {
      merged = Object.assign(this, new.target);
      merged.name = "";
      return merged;
    }
  }
  closure_13 = SyntheticError;
  closure_3 = SyntheticError;
  closure_5 = false;
  closure_6 = "RN$ErrorExtraDataKey";
  closure_8 = 0;
  closure_10 = false;
  closure_12 = { decoratedExtraDataKey: "RN$ErrorExtraDataKey", handleException() { /* body not rendered: F1576 */ }, installConsoleErrorReporter() { /* body not rendered: F1578 */ }, SyntheticError, unstable_setExceptionDecorator() { /* body not rendered: F1573 */ } };
}
