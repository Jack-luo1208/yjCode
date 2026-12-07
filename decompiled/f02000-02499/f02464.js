function rawToPerformanceEntryType(arg0) {
  const tmp = closure_1_5;
  if (closure_1_5.MARK >= arg0) {
    return "mark";
  } else if (tmp.MEASURE >= arg0) {
    return "measure";
  } else if (tmp.EVENT >= arg0) {
    return "event";
  } else if (tmp.LONGTASK >= arg0) {
    return "longtask";
  } else if (tmp.RESOURCE >= arg0) {
    return "resource";
  } else {
    const _TypeError = TypeError;
    const _HermesInternal = HermesInternal;
    const self = this;
    const self2 = this;
    const typeError = new TypeError("rawToPerformanceEntryType: unexpected performance entry type received: " + arg0);
    throw typeError;
  }
}
