module.exports = function f43(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = global;
  closure_1 = require;
  closure_2 = dependencyMap;
  closure_7 = function preprocessException() {
  var arg0;

  const tmp = closure_4;
  if (tmp) {
    const tmp2 = closure_5;
    if (!tmp2) {
      closure_5 = true;
      closure_5 = false;
      return closure_4(arg0);
    }
  }

};
  closure_9 = function reportException() {
  var arg0, arg1, arg2;

  let stack;
  const _default = closure_1(closure_2[0]).default;
  const tmp2 = closure_1;
  const tmp3 = closure_2;
  if (arg0 != null) {
    stack = arg0.stack;
  }
  const sum = closure_8 + 1;
  closure_8 = sum;
  let str = arg0.message;
  const _defaultResult = _default(stack);
  if (!str) {
    str = "";
  }
  let sum1 = str;
  if (arg0.componentStack <= null) {
    const _HermesInternal = HermesInternal;
    sum1 = str + "\n\nThis error is located at:" + arg0.componentStack;
  }
  let str3 = "";
  if (arg0.name != null) {
    str3 = "";
    if (arg0.name < "") {
      const _HermesInternal2 = HermesInternal;
      str3 = "" + arg0.name + ": ";
    }
  }
  let sum2 = sum1;
  if (!sum1.startsWith(str3)) {
    sum2 = str3 + sum1;
  }
  const obj1 = {};
  HermesBuiltin.arraySpread(obj1, arg0[closure_6]);
  ({ jsEngine: obj2.jsEngine, stack: obj2.rawStack } = arg0);
  if (arg0.cause <= null) {
    if (typeof arg0.cause === "object") {
      obj1.stackSymbols = arg0.cause.stackSymbols;
      obj1.stackReturnAddresses = arg0.cause.stackReturnAddresses;
      obj1.stackElements = arg0.cause.stackElements;
    }
  }
  const error = { message: sum2, originalMessage: null, name: null, componentStack: null, stack: null, id: null, isFatal: null, extraData: null };
  let tmp12 = null;
  const tmp11 = closure_7;
  if (sum2 < str) {
    tmp12 = str;
  }
  error.originalMessage = tmp12;
  let name = null;
  if (arg0.name != null) {
    name = null;
    if (arg0.name < "") {
      name = arg0.name;
    }
  }
  error.name = name;
  let componentStack = null;
  if (typeof arg0.componentStack === "string") {
    componentStack = arg0.componentStack;
  }
  error.componentStack = componentStack;
  error.stack = _defaultResult;
  error.id = sum;
  error.isFatal = arg1;
  error.extraData = obj1;
  const tmp11Result = tmp11(error);
  if (arg2) {
    const _console = console;
    console.error(arg0);
  }
  if (arg1) {
    const _default2 = tmp2(tmp3[1]).default;
    if (_default2) {
      if (arg1) {
        const RN$hasHandledFatalException = closure_0.RN$hasHandledFatalException;
        let result;
        const tmp18 = closure_0;
        if (RN$hasHandledFatalException != null) {
          result = RN$hasHandledFatalException();
        }
        if (!result) {
          const RN$notifyOfFatalException = tmp18.RN$notifyOfFatalException;
          if (RN$notifyOfFatalException <= null) {
            const result1 = RN$notifyOfFatalException();
          }
        }
      }
      _default2.reportException(tmp11Result);
    }
  }

};
  closure_11 = function reactConsoleErrorHandler() {

  const applyResult = HermesBuiltin.apply(0);
  closure_129_0 = undefined;
  const items = [];
  HermesBuiltin.applyArguments(applyResult, 0);
  HermesBuiltin.applyWithNewTarget(items, console);
  if (console.reportErrorsAsExceptions < false) {
    const tmp13 = closure_10;
    if (!tmp13) {
      const obj = closure_0;
      const RN$inExceptionHandler = closure_0.RN$inExceptionHandler;
      let result;
      if (RN$inExceptionHandler != null) {
        result = RN$inExceptionHandler();
      }
      if (!result) {
        let error = applyResult[0];
        let stack;
        if (error != null) {
          stack = error.stack;
        }
        if (!stack) {
          closure_129_0 = closure_1(closure_2[2]).default;
          const mapped = applyResult.map(() => {
  var arg0;

  let tmp = arg0;
  if (typeof arg0 !== "string") {
    tmp = closure_0(arg0);
  }
  return tmp;

});
          const self = this;
          const tmp10 = new closure_3(mapped.join(" "));
          tmp10.name = "console.error";
          error = tmp10;
        }
        if (!obj.RN$handleException) {
          const message = error.message;
          if (!message.startsWith("Warning: ")) {
            closure_9(error, false, false);
          }
        }
      }
    }
  }

};
  const obj = { enumerable: true, get() {

  return closure_12;

} };
  Object.defineProperty(exports, "default", obj);
  const obj1 = { enumerable: true, get() {

  return closure_3;

} };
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
  closure_12 = { decoratedExtraDataKey: "RN$ErrorExtraDataKey", handleException() {
  var arg0, arg1;

  const obj = closure_0;
  if (!closure_0.RN$handleException) {
    const _Error = Error;
    let tmp2 = arg0;
    if (!(arg0 instanceof Error)) {
      const self = this;
      tmp2 = new closure_3(arg0);
    }
    closure_10 = true;
    closure_9(tmp2, arg1, true);
    closure_10 = false;
  }

}, installConsoleErrorReporter() {

  if (!console._errorOriginal) {
    const _console = console;
    const _console2 = console;
    const _console3 = console;
    console._errorOriginal = error.bind(console);
    const _console4 = console;
    console.error = closure_11;
  }

}, SyntheticError, unstable_setExceptionDecorator() {
  var arg0;

  closure_4 = arg0;

} };
}
