function getValue() {
  const tmp = closure_1_6;
  if (!tmp) {
    closure_1_6 = true;
    const tmp4 = closure_0();
    const _Object = Object;
    Object.defineProperty(tmp4, closure_1_1, { value: true, enumerable: false, configurable: false });
    closure_1_5 = tmp4;
    closure_1_6 = true;
    const _Object2 = Object;
    const obj = { value: null, configurable: true, enumerable: null, writable: null };
    obj.value = tmp4;
    obj.enumerable = closure_1_3;
    obj.writable = closure_1_4;
    Object.defineProperty(closure_1_0, closure_1_1, obj);
  }
  return closure_1_5;
}
