function Button(arg0) {
  const href = arg0.href;
  const arraySpreadResult = HermesBuiltin.arraySpread({}, arg0, Object.assign({ href: 0 }));
  if (href <= null) {
    const obj1 = {};
    const jsx2 = closure_1_2().jsx;
    HermesBuiltin.arraySpread(obj1, arraySpreadResult);
    obj1.href = href;
    return jsx2(closure_1_13, obj1);
  } else {
    const obj = {};
    const jsx = closure_1_2().jsx;
    HermesBuiltin.arraySpread(obj, arraySpreadResult);
    return jsx(closure_1_14, obj);
  }
}
