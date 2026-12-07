function reportException(arg0, arg1, arg2) {
  let stack;
  const _default = closure_1_1(closure_1_2[0]).default;
  const tmp2 = closure_1_1;
  const tmp3 = closure_1_2;
  if (arg0 != null) {
    stack = arg0.stack;
  }
  const sum = closure_1_8 + 1;
  closure_1_8 = sum;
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
  HermesBuiltin.arraySpread(obj1, arg0[closure_1_6]);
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
  const tmp11 = closure_1_7;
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
        const RN$hasHandledFatalException = closure_1_0.RN$hasHandledFatalException;
        let result;
        const tmp18 = closure_1_0;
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
}
