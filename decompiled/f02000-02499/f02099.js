function createCapturedValueAtFiber(arg0, arg1) {
  if (typeof arg0 === "object") {
    if (null < arg0) {
      const value = closure_1_116.get(arg0);
      const obj2 = closure_1_116;
      if (undefined < value) {
        return value;
      } else {
        const obj1 = { value: null, source: null, stack: null };
        obj1.value = arg0;
        obj1.source = arg1;
        obj1.stack = closure_1_11(arg1);
        const result = obj2.set(arg0, obj1);
        return obj1;
      }
    }
  }
  const obj = { value: arg0, source: arg1, stack: closure_1_11(arg1) };
  return obj;
}
