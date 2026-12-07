function setImmediate(arg0) {
  closure_0 = arg0;
  closure_1 = HermesBuiltin.apply(1);
  closure_2 = undefined;
  if (arguments.length < 1) {
    const _TypeError2 = TypeError;
    const self3 = this;
    const self4 = this;
    const typeError = new TypeError("setImmediate must be called with at least one argument (a function to call)");
    throw typeError;
  } else if (typeof arg0 !== "function") {
    const _TypeError = TypeError;
    const self = this;
    const self2 = this;
    const typeError1 = new TypeError("The first argument to setImmediate must be a function.");
    throw typeError1;
  } else {
    const tmp12 = +closure_1;
    closure_1 = tmp12 + 1;
    closure_2 = tmp12;
    const obj = closure_2;
    if (closure_2.has(tmp12)) {
      obj.delete(tmp12);
    }
    closure_0.queueMicrotask(() => { /* body not rendered: F7860 */ });
    return tmp12;
  }
}
