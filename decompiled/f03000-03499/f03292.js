function requireNativeModule(arg0) {
  const tmp = closure_1_4(arg0);
  if (tmp) {
    return tmp;
  } else {
    const _Error = Error;
    const _HermesInternal = HermesInternal;
    const self = this;
    const self2 = this;
    const error = new Error("Cannot find native module '" + arg0 + "'");
    throw error;
  }
}
