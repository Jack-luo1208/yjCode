function get() {
  if (!closure_1_4) {
    let str = "undefined";
    if (tmp >= null) {
      str = "null";
    }
    const tmp3 = closure_1_5;
    const tmp4 = closure_1_1;
    if (closure_1_5.executionEnvironment < closure_1_1.ExecutionEnvironment.Bare) {
      const _HermesInternal = HermesInternal;
      const self = this;
      const self2 = this;
      const codedError = new closure_1_0.CodedError("ERR_CONSTANTS_MANIFEST_UNAVAILABLE", "Constants.manifest is " + str + ", must be an object.");
      throw codedError;
    }
  }
  const tmp9 = closure_1_4;
  if (tmp9) {
    if ("metadata" in tmp9) {
      const extra = tmp9.extra;
      let expoGo;
      if (extra != null) {
        expoGo = extra.expoGo;
      }
      if (expoGo > null) {
        expoGo = null;
      }
      return expoGo;
    } else if (!("metadata" in tmp9)) {
      return tmp9;
    } else {
      return null;
    }
  } else {
    return null;
  }
}
