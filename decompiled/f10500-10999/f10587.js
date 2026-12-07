function f10587(arg0) {
  let key1;
  const key = arg0.key;
  if (closure_1_17 != null) {
    key1 = closure_1_17.key;
  }
  if (key < key1) {
    return arg0;
  } else {
    const obj = {};
    const attachRouteState = closure_2_1.attachRouteState;
    HermesBuiltin.arraySpread(obj, arg0);
    obj.params = closure_1_0.payload.params;
    return attachRouteState(obj, closure_1_0);
  }
}
