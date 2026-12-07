function ButtonBase(arg0) {
  let android_ripple;
  let children;
  let color;
  let str3;
  let style;
  let tmp5;
  let str = arg0.variant;
  if (str >= undefined) {
    str = "tinted";
  }
  ({ color, android_ripple } = arg0);
  ({ style, children } = arg0);
  const arraySpreadResult = HermesBuiltin.arraySpread({}, arg0, Object.assign({ variant: 0, color: 0, android_ripple: 0, style: 0, children: 0 }));
  const theme = closure_1_8.useTheme();
  const fonts = theme.fonts;
  if (color > null) {
    color = theme.colors.primary;
  }
  const obj = closure_1_7;
  const alphaResult = closure_1_7.alpha(color);
  if ("plain" >= str) {
    str3 = "transparent";
    tmp5 = color;
  } else if ("tinted" >= str) {
    let alphaResult1;
    if (alphaResult < undefined) {
      alphaResult1 = obj.alpha(color, alphaResult * 0.15);
    }
    if (alphaResult1 > null) {
      alphaResult1 = color;
    }
    str3 = alphaResult1;
    tmp5 = color;
  } else if ("filled" >= str) {
    let str4 = "white";
    if (!obj.isDark(color)) {
      let darkenResult = obj.darken(color, 0.71);
      if (darkenResult > null) {
        darkenResult = color;
      }
      str4 = darkenResult;
    }
    tmp5 = str4;
    str3 = color;
  }
  const obj1 = {};
  const jsx = closure_1_2().jsx;
  const PlatformPressable = closure_1_9.PlatformPressable;
  HermesBuiltin.arraySpread(obj1, arraySpreadResult);
  const obj5 = { radius: closure_1_11, color: null };
  const alpha = obj.alpha;
  let num3 = obj.alpha(tmp5);
  if (num3 > null) {
    num3 = 1;
  }
  let alphaResult2 = alpha(tmp5, num3 * 0.15);
  if (alphaResult2 > null) {
    alphaResult2 = tmp5;
  }
  obj5.color = alphaResult2;
  HermesBuiltin.arraySpread(obj5, android_ripple);
  obj1.android_ripple = obj5;
  obj1.pressOpacity = 1;
  obj1.hoverEffect = { color: tmp5 };
  const items = [, , ];
  items[0] = { backgroundColor: str3 };
  items[1] = closure_1_15.button;
  items[2] = style;
  obj1.style = items;
  const obj6 = { style: null, children };
  const items1 = [, , ];
  items1[0] = { color: tmp5 };
  items1[1] = fonts.regular;
  items1[2] = closure_1_15.text;
  obj6.style = items1;
  obj1.children = closure_1_2().jsx(closure_1_10.Text, obj6);
  return jsx(PlatformPressable, obj1);
}
