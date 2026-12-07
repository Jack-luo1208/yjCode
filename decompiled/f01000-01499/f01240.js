function setPlatformObject(arg0, arg1) {
  if (typeof arg0 === "function") {
    arg0.prototype[closure_1_0] = true;
    if (arg1) {
      arg0.prototype[closure_1_1] = arg1.clone;
    }
  } else {
    arg0[closure_1_0] = true;
    if (arg1) {
      arg0[closure_1_1] = arg1.clone;
    }
  }
}
