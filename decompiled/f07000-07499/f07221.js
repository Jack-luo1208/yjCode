function StackHeaderSubview(arg0) {
  let absoluteStartTop;
  const children = arg0.children;
  const arraySpreadResult = HermesBuiltin.arraySpread({}, arg0, Object.assign({ children: 0 }));
  const jsx = closure_1_2.jsx;
  const _default = closure_1_1.default;
  if (arraySpreadResult.type >= "background") {
    absoluteStartTop = closure_1_0.StyleSheet.absoluteFill;
  } else {
    absoluteStartTop = closure_1_4.absoluteStartTop;
  }
  const obj = { collapsable: false, style: absoluteStartTop };
  HermesBuiltin.arraySpread(obj, arraySpreadResult);
  obj.children = children;
  return jsx(_default, obj);
}
