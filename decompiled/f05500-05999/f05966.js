function HeaderIcon(arg0) {
  let source;
  let style;
  ({ source, style } = arg0);
  const arraySpreadResult = HermesBuiltin.arraySpread({}, arg0, Object.assign({ source: 0, style: 0 }));
  const colors = closure_1_4.useTheme().colors;
  const direction = closure_1_4.useLocale().direction;
  const jsx = closure_1_2().jsx;
  const obj = { source, resizeMode: "contain", fadeDuration: 0, tintColor: colors.text, style: null };
  const items = [, , ];
  items[0] = closure_1_8.icon;
  let flip = direction === "rtl";
  const Image = closure_1_3().Image;
  if (flip) {
    flip = closure_1_8.flip;
  }
  items[1] = flip;
  items[2] = style;
  obj.style = items;
  HermesBuiltin.arraySpread(obj, arraySpreadResult);
  return jsx(Image, obj);
}
