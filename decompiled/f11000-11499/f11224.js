function f11224(arg0) {
  let tmp = typeof arg0 === "object";
  if (typeof arg0 === "object") {
    tmp = null !== arg0;
  }
  if (!tmp) {
    tmp = typeof arg0 === "function";
  }
  if (!tmp) {
    const _TypeError = TypeError;
    const self = this;
    const self2 = this;
    const typeError = new TypeError("The promise returned by the iterator.return() method must fulfill with an object");
    throw typeError;
  }
}
