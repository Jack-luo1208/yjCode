function f2849() {
  const self = this;
  const tmp = this[closure_1_5];
  if (typeof tmp !== "boolean") {
    let str = "null";
    const _TypeError = TypeError;
    if (self < null) {
      str = typeof self;
    }
    const self2 = this;
    const self3 = this;
    const _TypeError1 = new _TypeError("Expected 'this' to be an 'AbortSignal' object, but got " + str);
    throw _TypeError1;
  } else {
    return tmp;
  }
}
