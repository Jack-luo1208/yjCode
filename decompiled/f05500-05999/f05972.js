function HeaderBackground(arg0) {
  const style = arg0.style;
  const arraySpreadResult = HermesBuiltin.arraySpread({}, arg0, Object.assign({ style: 0 }));
  const theme = closure_1_4.useTheme();
  const colors = theme.colors;
  const dark = theme.dark;
  const jsx = closure_1_2().jsx;
  const items = [, , ];
  items[0] = closure_1_6.container;
  const obj = { backgroundColor: colors.card, borderBottomColor: colors.border };
  const View = closure_1_3().Animated.View;
  let tmp4 = closure_1_3().Platform.OS === "ios";
  if (tmp4) {
    let str = "rgba(0, 0, 0, 1)";
    if (dark) {
      str = "rgba(255, 255, 255, 0.45)";
    }
    const obj1 = { shadowColor: null };
    obj1.shadowColor = str;
    tmp4 = obj1;
  }
  const obj4 = { style: null };
  HermesBuiltin.arraySpread(obj, tmp4);
  items[1] = obj;
  items[2] = style;
  obj4.style = items;
  HermesBuiltin.arraySpread(obj4, arraySpreadResult);
  return jsx(View, obj4);
}
