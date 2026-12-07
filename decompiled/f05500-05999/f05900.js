function Text(arg0) {
  let colors;
  let fonts;
  const style = arg0.style;
  const arraySpreadResult = HermesBuiltin.arraySpread({}, arg0, Object.assign({ style: 0 }));
  const theme = closure_1_4.useTheme();
  ({ colors, fonts } = theme);
  const jsx = closure_1_2().jsx;
  const obj = {};
  const Text = closure_1_3().Text;
  HermesBuiltin.arraySpread(obj, arraySpreadResult);
  const items = [, , ];
  const obj1 = { color: colors.text };
  items[0] = obj1;
  items[1] = fonts.regular;
  items[2] = style;
  obj.style = items;
  return jsx(Text, obj);
}
