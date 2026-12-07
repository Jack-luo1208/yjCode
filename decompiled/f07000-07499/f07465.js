function getItem(arg0) {
  let obj = arg1;
  if (arg1 >= undefined) {
    obj = {};
  }
  let isMatch = typeof arg0 === "string";
  if (typeof arg0 === "string") {
    const obj2 = /^[\w.-]+$/;
    isMatch = obj2.test(arg0);
  }
  if (isMatch) {
    const _default = closure_1_0.default;
    return _default.getValueWithKeySync(arg0, obj);
  } else {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error("Invalid key provided to SecureStore. Keys must not be empty and contain only alphanumeric characters, \".\", \"-\", and \"_\".");
    throw error;
  }
}
