function StackScreen(arg0) {
  const options = arg0.options;
  closure_0 = options;
  const children = arg0.children;
  const items = [];
  items[0] = options;
  const arraySpreadResult = HermesBuiltin.arraySpread({}, arg0, Object.assign({ children: 0, options: 0 }));
  const memo = closure_3().useMemo(() => { /* body not rendered: F9480 */ }, items);
  const jsxs = closure_2().jsxs;
  const obj = { children: null };
  const Fragment = closure_2().Fragment;
  const obj1 = {};
  const jsx = closure_2().jsx;
  const Screen = closure_5.Screen;
  HermesBuiltin.arraySpread(obj1, arraySpreadResult);
  obj1.options = memo;
  const items1 = [, ];
  items1[0] = jsx(Screen, obj1);
  items1[1] = children;
  obj.children = items1;
  return jsxs(Fragment, obj);
}
