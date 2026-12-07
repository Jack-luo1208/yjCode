function assertNetworkTaskState(arg0, arg1, arg2) {
  if (!arg1.includes(arg0)) {
    const _Error = Error;
    const _HermesInternal = HermesInternal;
    const self = this;
    const self2 = this;
    const error = new Error("Cannot call " + arg2 + "() in state \"" + arg0 + "\"");
    throw error;
  }
}
