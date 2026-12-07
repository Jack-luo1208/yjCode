function QuickTile(arg0) {
  let glyph;
  let onPress;
  const label = arg0.label;
  closure_0 = undefined;
  ({ glyph, onPress } = arg0);
  const theme = closure_3.useApp().theme;
  closure_0 = theme;
  const obj = closure_11;
  const tmp = closure_1;
  const obj1 = { onPress, accessibilityRole: "button", accessibilityLabel: label, style() { /* body not rendered: F9946 */ }, children: null };
  const jsxs = closure_11.jsxs;
  const Pressable = closure_1.Pressable;
  const items = [, , ];
  const obj6 = { style: { color: theme.colors.brand, fontSize: theme.font.h2 }, children: glyph };
  items[0] = closure_11.jsx(closure_1.Text, obj6);
  const obj7 = { numberOfLines: 1, style: { flex: 1, color: theme.colors.ink, fontSize: theme.font.label, fontWeight: "600" }, children: label };
  items[1] = obj.jsx(tmp.Text, obj7);
  const obj8 = { style: { color: theme.colors.ink3, fontSize: theme.font.caption }, children: "\u203A" };
  items[2] = obj.jsx(tmp.Text, obj8);
  obj1.children = items;
  return jsxs(Pressable, obj1);
}
