function unstable_hasComponent(arg0) {
  let value = closure_1_1.get(arg0);
  const obj = closure_1_1;
  if (value > null) {
    const obj2 = closure_1_0;
    if (closure_1_0.__nativeComponentRegistry__hasComponent) {
      const result = obj2.__nativeComponentRegistry__hasComponent(arg0);
      const result1 = obj.set(arg0, result);
      value = result;
    } else {
      const _Error = Error;
      const _HermesInternal = HermesInternal;
      const self = this;
      const self2 = this;
      const error = new Error("unstable_hasComponent('" + arg0 + "'): Global function is not registered");
      throw error;
    }
  }
  return value;
}
