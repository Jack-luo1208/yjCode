function f9988(arg0) {
  let tmp5Result;
  let tmp7;
  let tmp8;
  let tmp8Result;
  closure_0 = arg0;
  const obj = closure_1_5;
  const tmp2 = arg0.id === closure_5;
  closure_1 = tmp2;
  const obj2 = closure_1_15;
  const tmp3 = closure_1_1;
  const obj1 = { onPress() { /* body not rendered: F11000 */ }, accessibilityRole: "button", accessibilityLabel: null, accessibilityState: null, style: null, children: null };
  let name = arg0.name;
  const jsxs = closure_1_15.jsxs;
  const Pressable = closure_1_1.Pressable;
  const builtinMetaResult = closure_1_5.builtinMeta(arg0.key);
  if (name > null) {
    name = closure_1(obj.builtinMeta(arg0.key).labelKey);
  }
  const tmp5 = closure_1;
  if (arg0.enabled) {
    tmp5Result = tmp5("common.enabled");
    tmp7 = tmp5;
    tmp8 = tmp5;
  } else {
    tmp5Result = tmp5("common.disabled");
    tmp7 = tmp5;
    tmp8 = tmp5;
  }
  obj1.accessibilityLabel = "" + name + " \u00B7 " + tmp5Result;
  obj1.accessibilityState = { selected: tmp2 };
  obj1.style = function style() { /* body not rendered: F11001 */ };
  const obj13 = { style: null, children: null };
  const obj14 = { flexDirection: "row", alignItems: "center", gap: closure_1_14.space.sm, flexWrap: "wrap" };
  obj13.style = obj14;
  const obj15 = { style: null, children: null };
  const tmp9 = closure_0;
  const obj16 = { color: closure_0.colors.ink, fontSize: closure_0.font.body, fontWeight: "700" };
  obj15.style = obj16;
  let name2 = arg0.name;
  const jsxs2 = obj2.jsxs;
  const View = tmp3.View;
  const jsx = obj2.jsx;
  const Text = tmp3.Text;
  if (name2 > null) {
    name2 = tmp7(obj.builtinMeta(arg0.key).labelKey);
  }
  obj15.children = name2;
  const items = [, , , , ];
  items[0] = jsx(Text, obj15);
  const tmp10 = closure_1_8;
  let str3 = "accent";
  const jsx2 = obj2.jsx;
  const Tag = closure_1_8.Tag;
  if (arg0.builtin) {
    str3 = "neutral";
  }
  const obj17 = { tone: str3, label: null };
  if (arg0.builtin) {
    tmp8Result = tmp8("modes.builtin");
  } else {
    tmp8Result = tmp8("modes.custom");
  }
  obj17.label = tmp8Result;
  items[1] = jsx2(Tag, obj17);
  let jsx3Result = null;
  if (arg0.locked) {
    const obj18 = { tone: "risk", label: null };
    const jsx3 = obj2.jsx;
    const Tag2 = tmp10.Tag;
    obj18.label = tmp8("modes.locked");
    jsx3Result = jsx3(Tag2, obj18);
  }
  items[2] = jsx3Result;
  let jsx4Result = null;
  if (!arg0.locked) {
    let tmp8Result1;
    let str7 = "muted";
    const jsx4 = obj2.jsx;
    const Tag3 = tmp10.Tag;
    if (arg0.enabled) {
      str7 = "ok";
    }
    const obj19 = { tone: null, dot: true, label: null };
    obj19.tone = str7;
    if (arg0.enabled) {
      tmp8Result1 = tmp8("common.enabled");
    } else {
      tmp8Result1 = tmp8("common.disabled");
    }
    obj19.label = tmp8Result1;
    jsx4Result = jsx4(Tag3, obj19);
  }
  items[3] = jsx4Result;
  let jsx5Result = null;
  if (tmp2) {
    const obj20 = { tone: "brand", label: null };
    const jsx5 = obj2.jsx;
    const Tag4 = tmp10.Tag;
    obj20.label = tmp8("modes.current");
    jsx5Result = jsx5(Tag4, obj20);
  }
  items[4] = jsx5Result;
  obj13.children = items;
  const items1 = [, ];
  items1[0] = jsxs2(View, obj13);
  const obj21 = { numberOfLines: 2, style: { color: tmp9.colors.ink3, fontSize: tmp9.font.caption }, children: tmp8(builtinMetaResult.descriptionKey) };
  items1[1] = obj2.jsx(tmp3.Text, obj21);
  obj1.children = items1;
  return jsxs(Pressable, obj1, arg0.id);
}
