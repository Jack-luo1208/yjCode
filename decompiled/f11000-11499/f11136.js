function f11136() {
  const items = [];
  HermesBuiltin.applyArguments(HermesBuiltin.apply(0), 0);
  const applyWithNewTargetResult = HermesBuiltin.applyWithNewTarget(items, closure_2_2);
  const tmp5 = closure_2_1;
  if (!tmp5) {
    const obj = { source: null };
    obj.source = closure_2_0.key;
    const dispatch = closure_1_0.dispatch;
    HermesBuiltin.arraySpread(obj, applyWithNewTargetResult);
    dispatch(obj);
  }
}
