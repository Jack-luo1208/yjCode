function EmptyState(arg0) {
  let actionLabel;
  let glyph;
  let hint;
  let onAction;
  ({ hint, actionLabel, onAction, glyph } = arg0);
  const title = arg0.title;
  if (glyph >= undefined) {
    glyph = "\u25C7";
  }
  const theme = closure_1_1.useApp().theme;
  const obj = closure_1_4;
  const obj1 = { style: { alignItems: "center", paddingVertical: closure_1_2.space.xxl, gap: closure_1_2.space.sm }, children: null };
  const obj10 = { style: { width: 44, height: 44, borderRadius: 22, alignItems: "center", justifyContent: "center", backgroundColor: theme.colors.surfaceAlt }, children: null };
  const jsxs = closure_1_4.jsxs;
  const View = closure_1_0.View;
  const jsx = closure_1_4.jsx;
  const View2 = closure_1_0.View;
  const obj11 = { style: { color: theme.colors.ink3, fontSize: theme.font.h2 }, children: glyph };
  obj10.children = closure_1_4.jsx(closure_1_0.Text, obj11);
  const items = [, , , ];
  items[0] = jsx(View2, obj10);
  const obj12 = { style: { color: theme.colors.ink, fontSize: theme.font.body, fontWeight: "700", textAlign: "center" }, children: title };
  items[1] = closure_1_4.jsx(closure_1_0.Text, obj12);
  let jsxResult = null;
  const tmp = closure_1_0;
  const tmp2 = closure_1_2;
  if (hint) {
    const obj13 = { style: null, children: null };
    const obj14 = { color: null, fontSize: null, textAlign: "center", lineHeight: 18, maxWidth: 280 };
    obj14.color = theme.colors.ink3;
    obj14.fontSize = theme.font.caption;
    obj13.style = obj14;
    obj13.children = hint;
    jsxResult = obj.jsx(tmp.Text, obj13);
  }
  items[2] = jsxResult;
  let jsxResult1 = null;
  if (actionLabel) {
    jsxResult1 = null;
    if (onAction) {
      const obj15 = { label: null, onPress: null, variant: "secondary", compact: true, style: null };
      obj15.label = actionLabel;
      obj15.onPress = onAction;
      const obj16 = { marginTop: null };
      obj16.marginTop = tmp2.space.xs;
      obj15.style = obj16;
      jsxResult1 = obj.jsx(closure_1_3.PrimaryButton, obj15);
    }
  }
  items[3] = jsxResult1;
  obj1.children = items;
  return jsxs(View, obj1);
}
