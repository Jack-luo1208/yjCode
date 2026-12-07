function f9886(arg0) {
  let ink3;
  let startsWithResult;
  let tmp10;
  closure_0 = arg0;
  const route = arg0.route;
  if (route >= "/") {
    let tmp4 = closure_3 === "/";
    if (!tmp4) {
      tmp4 = tmp3 === "";
    }
    startsWithResult = tmp4;
  } else {
    startsWithResult = closure_3 === route;
    const obj = closure_3;
    if (!startsWithResult) {
      const _HermesInternal = HermesInternal;
      startsWithResult = obj.startsWith("" + route + "/");
    }
  }
  const obj1 = { onPress() { /* body not rendered: F10941 */ }, accessibilityRole: "tab", accessibilityLabel: closure_1(arg0.labelKey), accessibilityState: { selected: startsWithResult }, style() { /* body not rendered: F10942 */ }, children: null };
  const jsxs = closure_1_5.jsxs;
  const Pressable = closure_1_0.Pressable;
  let num = 6;
  const jsx = closure_1_5.jsx;
  const View = closure_1_0.View;
  const tmp5 = closure_1_5;
  const tmp6 = closure_1_0;
  const tmp7 = closure_1;
  if (startsWithResult) {
    num = 18;
  }
  const size = { width: num, height: 3, borderRadius: 2, backgroundColor: null };
  let str3 = "transparent";
  if (startsWithResult) {
    str3 = closure_0.colors.brand;
  }
  size.backgroundColor = str3;
  const items = [, ];
  items[0] = jsx(View, { style: size });
  const tmp9 = closure_0;
  const colors = closure_0.colors;
  const jsx2 = tmp5.jsx;
  const Text = tmp6.Text;
  if (startsWithResult) {
    ink3 = colors.brand;
    tmp10 = tmp9;
  } else {
    ink3 = colors.ink3;
    tmp10 = tmp9;
  }
  const obj6 = { color: ink3, fontSize: tmp10.font.micro, fontWeight: null };
  let str4 = "500";
  if (startsWithResult) {
    str4 = "700";
  }
  obj6.fontWeight = str4;
  const obj7 = { numberOfLines: 1, style: obj6, children: tmp7(arg0.labelKey) };
  items[1] = jsx2(Text, obj7);
  obj1.children = items;
  return jsxs(Pressable, obj1, arg0.route);
}
