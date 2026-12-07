function f10011(arg0) {
  let label;
  let line;
  let tmp7;
  closure_0 = arg0;
  const id = arg0.id;
  const tmp = closure_6;
  if (arg0.id >= "custom") {
    label = closure_1("providers.templateCustom");
  } else {
    label = arg0.label;
  }
  const obj = { onPress() { /* body not rendered: F11022 */ }, accessibilityRole: "button", accessibilityLabel: "" + closure_1("providers.templateTitle") + ": " + label, accessibilityState: { selected: id === tmp }, style: null, children: null };
  const jsx = closure_1_14.jsx;
  const Pressable = closure_1_1.Pressable;
  const obj1 = { minHeight: closure_1_13.MIN_TOUCH, paddingHorizontal: closure_1_13.space.md, justifyContent: "center", borderRadius: closure_1_13.radius.control, borderWidth: 1, borderColor: null, backgroundColor: null };
  const tmp6 = closure_0;
  const colors = closure_0.colors;
  const tmp4 = closure_1_14;
  const tmp5 = closure_1_1;
  if (id === tmp) {
    line = colors.brand;
    tmp7 = tmp6;
  } else {
    line = colors.line;
    tmp7 = tmp6;
  }
  obj1.borderColor = line;
  const colors2 = tmp7.colors;
  obj1.backgroundColor = id === tmp ? colors2.brandSoft : colors2.surface;
  obj.style = obj1;
  const colors3 = tmp7.colors;
  const obj4 = { color: id === tmp ? colors3.brand : colors3.ink2, fontSize: tmp7.font.label, fontWeight: null };
  let str2 = "500";
  const jsx2 = tmp4.jsx;
  const Text = tmp5.Text;
  if (id === tmp) {
    str2 = "700";
  }
  obj4.fontWeight = str2;
  obj.children = jsx2(Text, { style: obj4, children: label });
  return jsx(Pressable, obj, arg0.id);
}
