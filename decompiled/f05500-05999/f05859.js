function Background(arg0) {
  const style = arg0.style;
  const arraySpreadResult = HermesBuiltin.arraySpread({}, arg0, Object.assign({ style: 0 }));
  const colors = closure_1_4.useTheme().colors;
  const jsx = closure_1_2().jsx;
  const obj = {};
  const View = closure_1_3().Animated.View;
  HermesBuiltin.arraySpread(obj, arraySpreadResult);
  const items = [, ];
  const obj1 = { flex: 1, backgroundColor: colors.background };
  items[0] = obj1;
  items[1] = style;
  obj.style = items;
  return jsx(View, obj);
}
