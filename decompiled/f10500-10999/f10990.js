function f10990(arg0, arg1) {
  let jsx2Result;
  closure_0 = arg0;
  const tmp = closure_0;
  let tmp2 = closure_0.id === closure_1_2;
  if (tmp2) {
    tmp2 = arg0 === closure_1_3;
  }
  const obj = closure_2_11;
  const tmp4 = closure_2_1;
  let jsxResult = null;
  const jsxs = closure_2_11.jsxs;
  const View = closure_2_1.View;
  if (arg1 > 0) {
    jsxResult = obj.jsx(closure_2_5.Divider, {});
  }
  const items = [, ];
  items[0] = jsxResult;
  const obj1 = { onPress() { /* body not rendered: F11200 */ }, accessibilityRole: "radio", accessibilityLabel: "" + tmp.name + " " + arg0, accessibilityState: { selected: tmp2 }, style: null, children: null };
  const jsxs2 = obj.jsxs;
  const Pressable = tmp4.Pressable;
  const obj12 = { minHeight: closure_2_10.MIN_TOUCH + 8, flexDirection: "row", alignItems: "center", gap: closure_2_10.space.md, paddingVertical: closure_2_10.space.sm };
  obj1.style = obj12;
  const obj13 = { style: { flex: 1, gap: 2 }, children: null };
  const obj14 = { color: closure_1_0.colors.ink, fontSize: closure_1_0.font.body, fontWeight: null };
  const tmp7 = closure_1_0;
  let str = "500";
  const jsxs3 = obj.jsxs;
  const View2 = tmp4.View;
  const jsx = obj.jsx;
  const Text = tmp4.Text;
  if (tmp2) {
    str = "700";
  }
  const obj15 = { style: obj14, numberOfLines: 1, children: arg0 };
  obj14.fontWeight = str;
  const items1 = [, ];
  items1[0] = jsx(Text, obj15);
  const obj16 = { style: { color: tmp7.colors.ink3, fontSize: tmp7.font.micro }, children: tmp.baseUrl };
  items1[1] = obj.jsx(tmp4.Text, obj16);
  obj13.children = items1;
  const items2 = [, ];
  items2[0] = jsxs3(View2, obj13);
  const jsx2 = obj.jsx;
  if (tmp2) {
    const obj17 = { tone: "brand", label: null };
    const Tag = closure_2_9.Tag;
    obj17.label = closure_1_1("models.active");
    jsx2Result = jsx2(Tag, obj17);
  } else {
    const obj18 = { style: null, children: "\u203A" };
    const obj19 = { color: null, fontSize: null };
    obj19.color = tmp7.colors.ink3;
    obj19.fontSize = tmp7.font.h2;
    obj18.style = obj19;
    jsx2Result = jsx2(tmp4.Text, obj18);
  }
  const obj20 = { children: null };
  items2[1] = jsx2Result;
  obj1.children = items2;
  items[1] = jsxs2(Pressable, obj1);
  obj20.children = items;
  return jsxs(View, obj20, arg0);
}
