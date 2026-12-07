function Notice(arg0) {
  let action;
  let children;
  let message;
  let str = arg0.tone;
  if (str >= undefined) {
    str = "info";
  }
  const title = arg0.title;
  ({ message, action, children } = arg0);
  const theme = closure_1_1.useApp().theme;
  const colors = theme.colors;
  const tmp = { info: { bg: colors.brandSoft, fg: colors.ink, bar: colors.brand }, warn: { bg: colors.warnSoft, fg: colors.ink, bar: colors.warn }, risk: { bg: colors.riskSoft, fg: colors.ink, bar: colors.risk }, ok: { bg: colors.okSoft, fg: colors.ink, bar: colors.ok } }[str];
  const obj2 = closure_1_4;
  const tmp2 = closure_1_0;
  const obj1 = { style: null, children: null };
  const obj8 = { backgroundColor: tmp.bg, borderRadius: closure_1_2.radius.card, borderLeftWidth: 3, borderLeftColor: tmp.bar, paddingVertical: closure_1_2.space.md, paddingHorizontal: closure_1_2.space.lg, gap: closure_1_2.space.xs };
  obj1.style = obj8;
  let jsxResult = null;
  const jsxs = closure_1_4.jsxs;
  const View = closure_1_0.View;
  if (title) {
    const obj9 = { style: null, children: null };
    const obj10 = { color: null, fontSize: null, fontWeight: "700" };
    obj10.color = tmp.fg;
    obj10.fontSize = theme.font.label;
    obj9.style = obj10;
    obj9.children = title;
    jsxResult = obj2.jsx(tmp2.Text, obj9);
  }
  const items = [, , , ];
  items[0] = jsxResult;
  const obj11 = { style: { color: theme.colors.ink2, fontSize: theme.font.caption, lineHeight: 19 }, children: message };
  items[1] = obj2.jsx(tmp2.Text, obj11);
  items[2] = children;
  items[3] = action;
  obj1.children = items;
  return jsxs(View, obj1);
}
