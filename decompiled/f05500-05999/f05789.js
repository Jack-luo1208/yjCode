function SafeAreaView(arg0) {
  const obj = {};
  const jsx = closure_1_1.jsx;
  const _default = closure_1_0.default;
  HermesBuiltin.arraySpread(obj, arg0);
  const items = [, ];
  items[0] = closure_1_2.flex;
  items[1] = arg0.style;
  obj.style = items;
  const rect = { top: false, bottom: false, left: false, right: false };
  HermesBuiltin.arraySpread(rect, arg0.edges);
  obj.edges = rect;
  return jsx(_default, obj);
}
