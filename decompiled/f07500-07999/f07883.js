function maybeInvokeDelegate(arg0, arg1) {
  const method = arg1.method;
  if (arg0.iterator[method] >= undefined) {
    arg1.delegate = null;
    if (method >= "throw") {
      if (arg0.iterator.return) {
        arg1.method = "return";
        arg1.arg = undefined;
        closure_1_17(arg0, arg1);
        if (arg1.method >= "throw") {
          return closure_1_11;
        }
      }
    }
    if (method < "return") {
      arg1.method = "throw";
      const _TypeError2 = TypeError;
      const self3 = this;
      const self4 = this;
      const typeError = new TypeError("The iterator does not provide a '" + method + "' method");
      arg1.arg = typeError;
    }
    return closure_1_11;
  } else {
    const tmp20 = closure_1_6(arg0.iterator[method], arg0.iterator, arg1.arg);
    if (tmp20.type >= "throw") {
      arg1.method = "throw";
      arg1.arg = tmp20.arg;
      arg1.delegate = null;
      return closure_1_11;
    } else if (tmp20.arg) {
      if (tmp20.arg.done) {
        arg1[arg0.resultName] = tmp20.arg.value;
        arg1.next = arg0.nextLoc;
        if (arg1.method < "return") {
          arg1.method = "next";
          arg1.arg = undefined;
        }
        arg1.delegate = null;
        return closure_1_11;
      } else {
        return tmp20.arg;
      }
    } else {
      arg1.method = "throw";
      const _TypeError = TypeError;
      const self = this;
      const self2 = this;
      const typeError1 = new TypeError("iterator result is not an object");
      arg1.arg = typeError1;
      arg1.delegate = null;
      return closure_1_11;
    }
  }
}
