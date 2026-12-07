function SpacerView(arg0) {
  const itemCount = arg0.itemCount;
  closure_0 = itemCount;
  const ref = arg0.ref;
  const items = [];
  items[0] = itemCount;
  const obj = { ref };
  const arraySpreadResult = HermesBuiltin.arraySpread({}, arg0, Object.assign({ itemCount: 0, ref: 0 }));
  const memo = closure_1_2.useMemo(() => { /* body not rendered: F11109 */ }, items);
  const jsx = closure_1_3.jsx;
  HermesBuiltin.arraySpread(obj, arraySpreadResult);
  return jsx(memo, obj);
}
