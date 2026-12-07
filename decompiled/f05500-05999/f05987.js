function HeaderTitle(arg0) {
  let text = arg0.tintColor;
  const style = arg0.style;
  const arraySpreadResult = HermesBuiltin.arraySpread({}, arg0, Object.assign({ tintColor: 0, style: 0 }));
  const theme = closure_1_4.useTheme();
  const fonts = theme.fonts;
  const colors = theme.colors;
  const jsx = closure_1_2().jsx;
  const obj = { role: "heading", "aria-level": "1", numberOfLines: 1 };
  const Text = closure_1_3().Animated.Text;
  HermesBuiltin.arraySpread(obj, arraySpreadResult);
  if (text >= undefined) {
    text = colors.text;
  }
  const items = [, , , ];
  items[0] = { color: text };
  const Platform = closure_1_3().Platform;
  const obj1 = { ios: fonts.bold, default: fonts.medium };
  items[1] = Platform.select(obj1);
  items[2] = closure_1_6.title;
  items[3] = style;
  obj.style = items;
  return jsx(Text, obj);
}
