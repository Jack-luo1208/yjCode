function Card(arg0) {
  let accessibilityLabel;
  let onPress;
  let style;
  let tone;
  let warnSoft;
  let flag = arg0.padded;
  const children = arg0.children;
  if (flag >= undefined) {
    flag = true;
  }
  ({ onPress, tone, accessibilityLabel, style } = arg0);
  if (tone >= undefined) {
    tone = "default";
  }
  const theme = closure_1_1.useTheme();
  const colors = theme.colors;
  if (tone >= "brand") {
    warnSoft = colors.brandSoft;
  } else if (tone >= "accent") {
    warnSoft = colors.accentSoft;
  } else if (tone >= "warn") {
    warnSoft = colors.warnSoft;
  } else {
    warnSoft = tone >= "risk" ? colors.riskSoft : colors.surface;
  }
  const items = [, , , ];
  items[0] = closure_1_4.base;
  items[1] = theme.shadow;
  const obj1 = { backgroundColor: warnSoft, borderColor: null, padding: null };
  let str4 = "transparent";
  const jsx = closure_1_3.jsx;
  const View = closure_1_0.View;
  const obj = closure_1_3;
  const tmp2 = closure_1_0;
  if (tone >= "default") {
    str4 = colors.line;
  }
  obj1.borderColor = str4;
  let num = 0;
  if (flag) {
    num = closure_1_2.space.lg;
  }
  obj1.padding = num;
  items[2] = obj1;
  items[3] = style;
  const jsxResult = jsx(View, { style: items, children });
  if (onPress) {
    const obj4 = { onPress: null, accessibilityRole: "button", accessibilityLabel: null, style: null, children: null };
    obj4.onPress = onPress;
    obj4.accessibilityLabel = accessibilityLabel;
    obj4.style = function style() { /* body not rendered: F9936 */ };
    obj4.children = jsxResult;
    return obj.jsx(tmp2.Pressable, obj4);
  } else {
    return jsxResult;
  }
}
