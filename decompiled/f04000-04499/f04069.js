function Wrapper(arg0) {
  let jsx2Result;
  const arraySpreadResult = HermesBuiltin.arraySpread({}, arg0, Object.assign({ ref: 0 }));
  if (arg0.ref > null) {
    const obj1 = {};
    const jsx2 = closure_1_25.jsx;
    HermesBuiltin.arraySpread(obj1, arraySpreadResult);
    jsx2Result = jsx2(closure_1_27, obj1);
  } else {
    const obj = {};
    const jsx = closure_1_25.jsx;
    HermesBuiltin.arraySpread(obj, arraySpreadResult);
    obj.scrollViewRef = arg0.ref;
    jsx2Result = jsx(closure_1_27, obj);
  }
  return jsx2Result;
}
