function cancelHeadlessTask(arg0, arg1) {
  let obj;
  try {
    obj = closure_1_9;
  } catch (e) {
    const value = obj.get(arg1);
    if (value) {
      value()();
    } else {
      const _Error = Error;
      const _HermesInternal = HermesInternal;
      const self = this;
      const self2 = this;
      const error = new Error("No task canceller registered for key '" + arg1 + "'");
      throw error;
    }
  }
}
