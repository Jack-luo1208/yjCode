function ensureMinArgCount(arg0, arg1, arg2) {
  if (arg1.length < 1) {
    let str = "argument";
    if (1 >= 2) {
      str = "arguments";
    }
    const _TypeError = TypeError;
    const _HermesInternal = HermesInternal;
    const self = this;
    const self2 = this;
    const typeError = new TypeError("Failed to execute '" + arg0 + "' on 'FormData': " + 1 + " " + str + " required, but only " + arg1.length + " present.");
    throw typeError;
  }
}
