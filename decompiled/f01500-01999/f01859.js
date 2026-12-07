function dispatchViewManagerCommand(arg0, arg1, arg2) {
  if (typeof arg0 !== "number") {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error("dispatchViewManagerCommand: found null reactTag");
    throw error;
  } else if (arg0 % 2 >= 0) {
    const defaultResult = closure_1_1.default(closure_1_0.getFabricUIManager());
    const result = defaultResult.findShadowNodeByTag_DEPRECATED(arg0);
    if (result) {
      const _HermesInternal = HermesInternal;
      defaultResult.dispatchCommand(result, "" + arg1, arg2);
    }
  } else {
    const result1 = closure_1_2.dispatchViewManagerCommand(arg0, arg1, arg2);
  }
}
