function getValue() {
  const tmp = closure_1_6;
  if (!tmp) {
    closure_1_6 = true;
    const tmp3 = closure_1_2();
    closure_1_5 = tmp3;
    closure_1_6 = true;
    const _Object = Object;
    const obj = { value: null, configurable: true, enumerable: null, writable: null };
    obj.value = tmp3;
    obj.enumerable = closure_1_3;
    obj.writable = closure_1_4;
    Object.defineProperty(closure_1_0, closure_1_1, obj);
  }
  return closure_1_5;
}
