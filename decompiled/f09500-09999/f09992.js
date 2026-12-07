function f9992(arg0, arg1) {
  closure_0 = arg0;
  const obj = closure_1_15;
  const tmp2 = closure_1_1;
  const obj1 = { paddingVertical: closure_1_14.space.md, borderTopWidth: null, borderTopColor: null, gap: null };
  const tmp3 = closure_1_14;
  let num = 1;
  const jsxs = closure_1_15.jsxs;
  const View = closure_1_1.View;
  if (arg1 === 0) {
    num = 0;
  }
  const obj19 = { style: obj1, children: null };
  obj1.borderTopWidth = num;
  const tmp4 = closure_0;
  obj1.borderTopColor = closure_0.colors.line;
  obj1.gap = tmp3.space.xs;
  const obj20 = { style: { flexDirection: "row", alignItems: "center", gap: tmp3.space.sm, flexWrap: "wrap" }, children: null };
  const tmp5 = closure_1_8;
  let str = "neutral";
  const jsxs2 = obj.jsxs;
  const View2 = tmp2.View;
  const jsx = obj.jsx;
  const Tag = closure_1_8.Tag;
  if (arg1 === 0) {
    str = "brand";
  }
  const obj21 = { tone: str, label: null };
  const tmp6 = closure_1;
  const obj22 = { version: arg0.version };
  obj21.label = closure_1("modes.versionN", obj22);
  const items = [, , ];
  items[0] = jsx(Tag, obj21);
  let jsx2Result = null;
  if (arg1 === 0) {
    const obj23 = { tone: "ok", label: null };
    const jsx2 = obj.jsx;
    const Tag2 = tmp5.Tag;
    obj23.label = tmp6("modes.current");
    jsx2Result = jsx2(Tag2, obj23);
  }
  items[1] = jsx2Result;
  const obj24 = { style: { color: tmp4.colors.ink3, fontSize: tmp4.font.micro, flex: 1 }, numberOfLines: 1, children: arg0.note };
  items[2] = obj.jsx(tmp2.Text, obj24);
  obj20.children = items;
  const items1 = [, , ];
  items1[0] = jsxs2(View2, obj20);
  const obj25 = { onPress() { /* body not rendered: F11002 */ }, accessibilityRole: "button", accessibilityLabel: "" + tmp6("modes.diffTitle") + " v" + arg0.version, style: { minHeight: tmp3.MIN_TOUCH, justifyContent: "center", paddingRight: tmp3.space.md }, children: null };
  const jsxs3 = obj.jsxs;
  const TagRow = tmp5.TagRow;
  const jsx3 = obj.jsx;
  const Pressable = tmp2.Pressable;
  const obj26 = { style: { color: tmp4.colors.brand, fontSize: tmp4.font.caption, fontWeight: "700" }, children: tmp6("modes.diffTitle") };
  obj25.children = obj.jsx(tmp2.Text, obj26);
  const items2 = [, ];
  items2[0] = jsx3(Pressable, obj25);
  let jsx4Result = null;
  if (arg1 !== 0) {
    jsx4Result = null;
    if (!closure_23.locked) {
      const obj27 = { onPress: null, accessibilityRole: "button", accessibilityLabel: null, style: null, children: null };
      obj27.onPress = function onPress() { /* body not rendered: F11003 */ };
      const jsx4 = obj.jsx;
      const Pressable2 = tmp2.Pressable;
      const _HermesInternal = HermesInternal;
      obj27.accessibilityLabel = "" + tmp6("modes.rollback") + " v" + arg0.version;
      const obj28 = { minHeight: null, justifyContent: "center" };
      obj28.minHeight = tmp3.MIN_TOUCH;
      obj27.style = obj28;
      const obj29 = { style: null, children: null };
      const obj30 = { color: null, fontSize: null, fontWeight: "700" };
      obj30.color = tmp4.colors.accent;
      obj30.fontSize = tmp4.font.caption;
      obj29.style = obj30;
      const jsx5 = obj.jsx;
      const Text = tmp2.Text;
      obj29.children = tmp6("modes.rollback");
      obj27.children = jsx5(Text, obj29);
      jsx4Result = jsx4(Pressable2, obj27);
    }
  }
  items2[1] = jsx4Result;
  items1[1] = jsxs3(TagRow, { children: items2 });
  let jsx7Result = null;
  if (closure_9 >= arg0.version) {
    let jsx6Result;
    const obj31 = { style: null, children: null };
    const obj32 = { backgroundColor: null, borderRadius: null, padding: null, gap: 2 };
    obj32.backgroundColor = tmp4.colors.surfaceAlt;
    obj32.borderRadius = tmp3.radius.chip;
    obj32.padding = tmp3.space.sm;
    obj31.style = obj32;
    const jsx7 = obj.jsx;
    const View3 = tmp2.View;
    const arr4 = closure_24;
    if (closure_24.length >= 0) {
      const obj33 = { style: null, children: null };
      const obj34 = { color: null, fontSize: null };
      obj34.color = tmp4.colors.ink3;
      obj34.fontSize = tmp4.font.caption;
      obj33.style = obj34;
      const jsx6 = obj.jsx;
      const Text2 = tmp2.Text;
      obj33.children = tmp6("modes.diffEmpty");
      jsx6Result = jsx6(Text2, obj33);
    } else {
      jsx6Result = arr4.map(() => { /* body not rendered: F11004 */ });
    }
    obj31.children = jsx6Result;
    jsx7Result = jsx7(View3, obj31);
  }
  items1[2] = jsx7Result;
  obj19.children = items1;
  return jsxs(View, obj19, "" + arg0.version + "-" + arg1);
}
