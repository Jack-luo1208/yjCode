function Touchable(arg0) {
  const obj = {};
  const jsx = closure_1_5.jsx;
  const ref = arg0.ref;
  HermesBuiltin.arraySpread(obj, HermesBuiltin.arraySpread({}, arg0, Object.assign({ ref: 0 })));
  obj.hostRef = ref;
  return jsx(closure_1_6, obj);
}
