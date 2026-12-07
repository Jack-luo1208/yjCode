function S(arg0, arg1, arg2) {
  if (typeof arg0 !== "function") {
    const _TypeError = TypeError;
    const self = this;
    const self2 = this;
    const typeError = new TypeError("Argument is not a function");
    throw typeError;
  } else {
    const _Function = Function;
    const call = apply.call;
    return tmp == call ? apply(arg1, arg2) : call(arg0, arg1, arg2);
  }
}
