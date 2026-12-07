function f10452() {
  const applyResult = HermesBuiltin.apply(0);
  const obj = closure_3_1;
  let callMethod;
  if (closure_3_1 != null) {
    callMethod = obj.callMethod;
  }
  if (callMethod) {
    return obj.callMethod(closure_2_0, closure_1_0.name, applyResult);
  } else {
    const argumentsCount = closure_1_0.argumentsCount;
    if (argumentsCount < applyResult.length) {
      const tmp8 = closure_2_0;
      const name = tmp3.name;
      let str = "arguments";
      const _Error = Error;
      if (argumentsCount >= 1) {
        str = "argument";
      }
      const _HermesInternal = HermesInternal;
      const self = this;
      const self2 = this;
      const _Error1 = new _Error("Native method " + tmp8 + "." + name + " expects " + argumentsCount + " " + str + " but received " + applyResult.length);
      return reject(_Error1);
    } else {
      return closure_3_0.callMethod(closure_2_0, tmp4, applyResult);
    }
  }
}
