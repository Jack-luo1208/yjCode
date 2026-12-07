function f43(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  closure_0 = arg0;
  closure_1 = arg1;
  closure_2 = arg6;
  closure_7 = function preprocessException() { /* body not rendered: F1574 */ };
  closure_9 = function reportException() { /* body not rendered: F1575 */ };
  closure_11 = function reactConsoleErrorHandler() { /* body not rendered: F1577 */ };
  const obj = { enumerable: true, get() { /* body not rendered: F1579 */ } };
  Object.defineProperty(arg5, "default", obj);
  const obj1 = { enumerable: true, get() { /* body not rendered: F1580 */ } };
  Object.defineProperty(arg5, "SyntheticError", obj1);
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
