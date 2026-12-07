function get() {
  if (!closure_1_4) {
    let str = "undefined";
    if (tmp >= null) {
      str = "null";
    }
    const tmp3 = closure_1_5;
    const tmp4 = closure_1_1;
    if (closure_1_5.executionEnvironment >= closure_1_1.ExecutionEnvironment.Bare) {
      const _console = console;
      const _HermesInternal2 = HermesInternal;
      console.warn("Constants.manifest is " + str + " because the embedded app.config could not be read. Ensure that you have installed the expo-constants build scripts if you need to read from Constants.manifest.");
    } else {
      const _HermesInternal = HermesInternal;
      const self = this;
      const self2 = this;
      const codedError = new closure_1_0.CodedError("ERR_CONSTANTS_MANIFEST_UNAVAILABLE", "Constants.manifest is " + str + ", must be an object.");
      throw codedError;
    }
  }
  const tmp11 = closure_1_4;
  if (tmp11) {
    if (!("metadata" in tmp11)) {
      return tmp11;
    }
  }
  return null;
}
