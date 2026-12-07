function Slot(arg0) {
  const contextKey = closure_1_4.useContextKey();
  const obj = closure_1_3();
  const useResult = obj.use(closure_1_13);
  let contextKey1;
  if (useResult != null) {
    contextKey1 = useResult.contextKey;
  }
  if (contextKey1 < contextKey) {
    const obj1 = {};
    const jsx = closure_1_2().jsx;
    HermesBuiltin.arraySpread(obj1, arg0);
    return jsx(closure_1_16, obj1);
  } else {
    return closure_1_2().jsx(closure_1_18, {});
  }
}
