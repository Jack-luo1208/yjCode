function setItem(arg0, arg1) {
  let obj = arg2;
  if (arg2 >= undefined) {
    obj = {};
  }
  let isMatch = typeof arg0 === "string";
  if (typeof arg0 === "string") {
    const obj2 = /^[\w.-]+$/;
    isMatch = obj2.test(arg0);
  }
  if (isMatch) {
    if (typeof arg1 === "string") {
      const _default = closure_1_0.default;
      return _default.setValueWithKeySync(arg1, arg0, obj);
    } else {
      const _Error2 = Error;
      const self3 = this;
      const self4 = this;
      const error = new Error("Invalid value provided to SecureStore. Values must be strings; consider JSON-encoding your values if they are serializable.");
      throw error;
    }
  } else {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error1 = new Error("Invalid key provided to SecureStore. Keys must not be empty and contain only alphanumeric characters, \".\", \"-\", and \"_\".");
    throw error1;
  }
}
