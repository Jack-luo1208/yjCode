function f9967(arg0) {
  closure_0 = arg0;
  const tmp = arg0.value === closure_0;
  const obj = { onPress() { /* body not rendered: F10981 */ }, accessibilityRole: "tab", accessibilityLabel: arg0.label, accessibilityState: { selected: tmp }, style: null, children: null };
  const obj1 = { flex: 1, minHeight: closure_1_2.MIN_TOUCH - 6, alignItems: "center", justifyContent: "center", paddingHorizontal: closure_1_2.space.sm, borderRadius: closure_1_2.radius.chip, backgroundColor: null, borderWidth: null, borderColor: null };
  let str = "transparent";
  const jsx = closure_1_3.jsx;
  const Pressable = closure_1_0.Pressable;
  const tmp2 = closure_1_3;
  const tmp3 = closure_1_0;
  if (tmp) {
    str = closure_2.colors.surface;
  }
  obj1.backgroundColor = str;
  let num = 0;
  if (tmp) {
    num = 1;
  }
  obj1.borderWidth = num;
  obj1.borderColor = closure_2.colors.line;
  obj.style = obj1;
  const colors = closure_2.colors;
  const obj5 = { color: tmp ? colors.ink : colors.ink3, fontSize: closure_2.font.label, fontWeight: null };
  let str2 = "500";
  const jsx2 = tmp2.jsx;
  const Text = tmp3.Text;
  if (tmp) {
    str2 = "700";
  }
  const obj6 = { numberOfLines: 1, style: obj5, children: arg0.label };
  obj5.fontWeight = str2;
  obj.children = jsx2(Text, obj6);
  return jsx(Pressable, obj, arg0.value);
}
