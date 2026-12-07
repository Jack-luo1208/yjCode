function SafeAreaListener(arg0) {
  let children;
  let style;
  closure_129_0 = arg0.onChange;
  ({ style, children } = arg0);
  const obj = {};
  const jsx = closure_1_3.jsx;
  const NativeSafeAreaProvider = closure_1_2.NativeSafeAreaProvider;
  HermesBuiltin.arraySpread(obj, HermesBuiltin.arraySpread({}, arg0, Object.assign({ onChange: 0, style: 0, children: 0 })));
  const items = [, ];
  items[0] = closure_1_7.fill;
  items[1] = style;
  obj.style = items;
  obj.onInsetsChange = function onInsetsChange() { /* body not rendered: F8620 */ };
  obj.children = children;
  return jsx(NativeSafeAreaProvider, obj);
}
