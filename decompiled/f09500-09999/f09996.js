function f9996(arg0) {
  closure_0 = arg0;
  const found = closure_3.find(() => { /* body not rendered: F11005 */ });
  closure_1 = found;
  if (found) {
    let line;
    let tmp12;
    const tmp4 = closure_16 === found.id;
    const obj = { onPress: null, accessibilityRole: "button", accessibilityLabel: null, accessibilityState: null, style: null, children: null };
    obj.onPress = function onPress() { /* body not rendered: F11006 */ };
    const jsx = closure_1_15.jsx;
    const Pressable = closure_1_1.Pressable;
    const _HermesInternal = HermesInternal;
    const tmp8 = closure_1("modes.createFrom");
    obj.accessibilityLabel = "" + tmp8 + " " + closure_1(arg0.labelKey);
    const obj1 = { selected: null };
    obj1.selected = tmp4;
    obj.accessibilityState = obj1;
    const obj6 = { minHeight: null, paddingHorizontal: null, justifyContent: "center", borderRadius: null, borderWidth: 1, borderColor: null, backgroundColor: null };
    obj6.minHeight = closure_1_14.MIN_TOUCH;
    obj6.paddingHorizontal = closure_1_14.space.md;
    obj6.borderRadius = closure_1_14.radius.control;
    const tmp11 = closure_0;
    const colors = closure_0.colors;
    const tmp5 = closure_1_15;
    const tmp6 = closure_1_1;
    const tmp7 = closure_1;
    if (tmp4) {
      line = colors.brand;
      tmp12 = tmp11;
    } else {
      line = colors.line;
      tmp12 = tmp11;
    }
    obj6.borderColor = line;
    const colors2 = tmp12.colors;
    obj6.backgroundColor = tmp4 ? colors2.brandSoft : colors2.surface;
    obj.style = obj6;
    const colors3 = tmp12.colors;
    const obj7 = { style: null, children: null };
    const obj8 = { color: null, fontSize: null, fontWeight: "600" };
    obj8.color = tmp4 ? colors3.brand : colors3.ink2;
    obj8.fontSize = tmp12.font.caption;
    obj7.style = obj8;
    const jsx2 = tmp5.jsx;
    const Text = tmp6.Text;
    obj7.children = tmp7(arg0.labelKey);
    obj.children = jsx2(Text, obj7);
    return jsx(Pressable, obj, arg0.key);
  } else {
    return null;
  }
}
