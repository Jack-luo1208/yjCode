function dispatch(arg0) {
  const tmp2 = closure_1_1;
  if (!tmp2) {
    const obj = { source: null };
    obj.source = closure_1_0.key;
    const dispatch = closure_2_0.dispatch;
    HermesBuiltin.arraySpread(obj, arg0);
    dispatch(obj);
  }
}
