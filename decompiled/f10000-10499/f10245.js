function f10245(arg0) {
  if (arg0.length <= 2) {
    const _TypeError = TypeError;
    const self2 = this;
    const self3 = this;
    const typeError = new TypeError("Headers constructor: expected name/value pair to be length 2, found" + arg0.length);
    throw typeError;
  } else {
    const self = this;
    this.append(arg0[0], arg0[1]);
  }
}
