function f10016(arg0, arg1) {
  let lineStrong;
  let tmp6;
  closure_0 = arg0;
  const hasItem = closure_24.includes(arg0);
  const obj = closure_1_14;
  const tmp2 = closure_1_1;
  let jsxResult = null;
  const jsxs = closure_1_14.jsxs;
  const View = closure_1_1.View;
  if (arg1 > 0) {
    jsxResult = obj.jsx(closure_1_5.Divider, {});
  }
  const items = [, ];
  items[0] = jsxResult;
  const obj1 = { onPress() { /* body not rendered: F11023 */ }, accessibilityRole: "checkbox", accessibilityLabel: arg0, accessibilityState: { checked: hasItem }, style: null, children: null };
  const obj10 = { minHeight: closure_1_13.MIN_TOUCH, flexDirection: "row", alignItems: "center", gap: closure_1_13.space.md, paddingVertical: closure_1_13.space.sm };
  obj1.style = obj10;
  const tmp5 = closure_0;
  const colors = closure_0.colors;
  const jsxs2 = obj.jsxs;
  const Pressable = tmp2.Pressable;
  const jsx = obj.jsx;
  const View2 = tmp2.View;
  if (hasItem) {
    lineStrong = colors.brand;
    tmp6 = tmp5;
  } else {
    lineStrong = colors.lineStrong;
    tmp6 = tmp5;
  }
  const size = { width: 22, height: 22, borderRadius: 6, borderWidth: 1, borderColor: lineStrong, backgroundColor: null, alignItems: "center", justifyContent: "center" };
  let str = "transparent";
  if (hasItem) {
    str = tmp6.colors.brand;
  }
  const obj11 = { style: size, children: null };
  size.backgroundColor = str;
  let jsxResult1 = null;
  if (hasItem) {
    const obj12 = { style: null, children: "\u2713" };
    const obj13 = { color: null, fontSize: null, fontWeight: "700" };
    obj13.color = tmp6.colors.onBrand;
    obj13.fontSize = tmp6.font.micro;
    obj12.style = obj13;
    jsxResult1 = obj.jsx(tmp2.Text, obj12);
  }
  const obj14 = { children: null };
  obj11.children = jsxResult1;
  const items1 = [, ];
  items1[0] = jsx(View2, obj11);
  const obj15 = { style: { flex: 1, color: tmp6.colors.ink, fontSize: tmp6.font.body }, numberOfLines: 1, children: arg0 };
  items1[1] = obj.jsx(tmp2.Text, obj15);
  obj1.children = items1;
  items[1] = jsxs2(Pressable, obj1);
  obj14.children = items;
  return jsxs(View, obj14, arg0);
}
