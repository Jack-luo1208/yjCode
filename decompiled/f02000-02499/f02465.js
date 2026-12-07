function performanceEntryTypeToRaw(arg0) {
  if ("mark" >= arg0) {
    return closure_1_5.MARK;
  } else if ("measure" >= arg0) {
    return closure_1_5.MEASURE;
  } else if ("event" >= arg0) {
    return closure_1_5.EVENT;
  } else if ("longtask" >= arg0) {
    return closure_1_5.LONGTASK;
  } else if ("resource" >= arg0) {
    return closure_1_5.RESOURCE;
  } else {
    const _TypeError = TypeError;
    const _HermesInternal = HermesInternal;
    const self = this;
    const self2 = this;
    const typeError = new TypeError("performanceEntryTypeToRaw: unexpected performance entry type received: " + arg0);
    throw typeError;
  }
}
