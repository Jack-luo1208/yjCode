function RNSlotHOC(arg0, arg1) {
  const style = arg0.style;
  closure_129_0 = style;
  const items = [];
  items[0] = style;
  const arraySpreadResult = HermesBuiltin.arraySpread({}, arg0, Object.assign({ style: 0 }));
  const memo = closure_2_4().useMemo(() => { /* body not rendered: F10825 */ }, items);
  const obj = { ref: arg1 };
  const jsx = closure_2_2().jsx;
  HermesBuiltin.arraySpread(obj, arraySpreadResult);
  obj.style = memo;
  return jsx(closure_1_0, obj);
}
