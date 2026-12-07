function LinkAppleZoom(arg0) {
  const result = closure_1_6.isZoomTransitionEnabled();
  const jsx = closure_1_2().jsx;
  if (result) {
    const obj1 = {};
    HermesBuiltin.arraySpread(obj1, arg0);
    return jsx(closure_1_9, obj1);
  } else {
    const obj = {};
    const Slot = closure_1_4.Slot;
    HermesBuiltin.arraySpread(obj, arg0);
    return jsx(Slot, obj);
  }
}
