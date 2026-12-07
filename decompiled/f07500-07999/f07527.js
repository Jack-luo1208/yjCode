function TextLink(arg0) {
  const label = arg0.label;
  const onPress = arg0.onPress;
  const theme = closure_1_3.useApp().theme;
  const obj = { onPress, accessibilityRole: "link", accessibilityLabel: label, hitSlop: 8, style() { /* body not rendered: F9947 */ }, children: null };
  const jsx = closure_1_11.jsx;
  const Pressable = closure_1_1.Pressable;
  const obj1 = { style: { color: theme.colors.brand, fontSize: theme.font.label, fontWeight: "700" }, children: label };
  obj.children = closure_1_11.jsx(closure_1_1.Text, obj1);
  return jsx(Pressable, obj);
}
