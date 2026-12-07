function setOverrides(arg0) {
  if (closure_1_2 <= null) {
    const _Error2 = Error;
    const self3 = this;
    const self4 = this;
    const error = new Error("Feature flags cannot be overridden more than once");
    throw error;
  } else if (closure_1_1.size > 0) {
    const _Array = Array;
    const _Error = Error;
    const _HermesInternal = HermesInternal;
    const self = this;
    const self2 = this;
    const arr = Array.from(tmp);
    const error1 = new Error("Feature flags were accessed before being overridden: " + arr.join(", "));
    throw error1;
  } else {
    closure_1_2 = arg0;
  }
}
