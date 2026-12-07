function Tag(arg0) {
  let str = arg0.tone;
  const label = arg0.label;
  if (str >= undefined) {
    str = "neutral";
  }
  let flag = arg0.dot;
  if (flag >= undefined) {
    flag = false;
  }
  const theme = closure_1_1.useTheme();
  const colors = theme.colors;
  const tmp2 = { neutral: { bg: colors.surfaceAlt, fg: colors.ink2 }, brand: { bg: colors.brandSoft, fg: colors.brand }, accent: { bg: colors.accentSoft, fg: colors.accent }, ok: { bg: colors.okSoft, fg: colors.ok }, warn: { bg: colors.warnSoft, fg: colors.warn }, risk: { bg: colors.riskSoft, fg: colors.risk }, muted: { bg: "transparent", fg: colors.ink3 } }[str];
  const obj2 = closure_1_3;
  const tmp3 = closure_1_0;
  const obj1 = { style: null, children: null };
  const obj8 = { flexDirection: "row", alignItems: "center", gap: 5, alignSelf: "flex-start", backgroundColor: tmp2.bg, borderRadius: closure_1_2.radius.chip, paddingHorizontal: 8, paddingVertical: 3 };
  obj1.style = obj8;
  let jsxResult = null;
  const jsxs = closure_1_3.jsxs;
  const View = closure_1_0.View;
  if (flag) {
    const obj9 = { style: null };
    const size = { width: 6, height: 6, borderRadius: 3, backgroundColor: null };
    size.backgroundColor = tmp2.fg;
    obj9.style = size;
    jsxResult = obj2.jsx(tmp3.View, obj9);
  }
  const items = [, ];
  items[0] = jsxResult;
  const obj10 = { style: { color: tmp2.fg, fontSize: theme.font.micro, fontWeight: "700", letterSpacing: 0.2 }, numberOfLines: 1, children: label };
  items[1] = obj2.jsx(tmp3.Text, obj10);
  obj1.children = items;
  return jsxs(View, obj1);
}
