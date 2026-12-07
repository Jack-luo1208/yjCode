function value(arg0) {
  if (typeof arg0 === "string") {
    const self = this;
    const call = closure_1_0.call;
    return tmp == call ? closure_1_0(arg0) : call(self, arg0);
  } else {
    return false;
  }
}
