function DebugContainer(arg0) {
  let contentStyle;
  let style;
  ({ contentStyle, style } = arg0);
  const obj = { style: null };
  const items = [, ];
  items[0] = style;
  items[1] = contentStyle;
  obj.style = items;
  const jsx = closure_1_1.jsx;
  const _default = closure_1_0.default;
  HermesBuiltin.arraySpread(obj, HermesBuiltin.arraySpread({}, arg0, Object.assign({ contentStyle: 0, style: 0 })));
  return jsx(_default, obj);
}
