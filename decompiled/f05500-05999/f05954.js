function MaskedView(arg0) {
  const children = arg0.children;
  const arraySpreadResult = HermesBuiltin.arraySpread({}, arg0, Object.assign({ children: 0 }));
  const tmp3 = closure_1_5;
  if (tmp3) {
    if (closure_1_4) {
      const obj = {};
      const jsx = closure_1_2().jsx;
      HermesBuiltin.arraySpread(obj, arraySpreadResult);
      obj.children = children;
      return jsx(tmp4, obj);
    }
  }
  return children;
}
