function f9954(arg0, arg1) {
  let tmp5Result;
  closure_0 = arg0;
  const obj = closure_1_13;
  const tmp = closure_1_1;
  let jsxResult = null;
  const jsxs = closure_1_13.jsxs;
  const View = closure_1_1.View;
  if (arg1 > 0) {
    jsxResult = obj.jsx(closure_1_4.Divider, {});
  }
  const items = [, ];
  items[0] = jsxResult;
  const obj1 = { style: null, children: null };
  const obj16 = { paddingVertical: closure_1_12.space.md, gap: closure_1_12.space.sm };
  obj1.style = obj16;
  const obj17 = { style: { flexDirection: "row", alignItems: "center", gap: closure_1_12.space.sm, flexWrap: "wrap" }, children: null };
  const obj18 = { style: null, children: arg0.name };
  const tmp4 = closure_0;
  const obj19 = { color: closure_0.colors.ink, fontSize: closure_0.font.body, fontWeight: "700", flexShrink: 1 };
  obj18.style = obj19;
  const jsxs2 = obj.jsxs;
  const View2 = tmp.View;
  const jsxs3 = obj.jsxs;
  const View3 = tmp.View;
  const items1 = [, , ];
  items1[0] = obj.jsx(tmp.Text, obj18);
  const obj20 = { tone: "neutral", label: null };
  const tmp5 = closure_1;
  const jsx = obj.jsx;
  const Tag = closure_1_5.Tag;
  const obj21 = { version: arg0.version };
  obj20.label = closure_1("knowledge.rules.version", obj21);
  items1[1] = jsx(Tag, obj20);
  let str = "muted";
  const jsx2 = obj.jsx;
  const Tag2 = closure_1_5.Tag;
  if (arg0.enabled) {
    str = "ok";
  }
  const obj22 = { tone: str, dot: true, label: null };
  if (arg0.enabled) {
    tmp5Result = tmp5("common.enabled");
  } else {
    tmp5Result = tmp5("common.disabled");
  }
  const obj23 = { children: null };
  obj22.label = tmp5Result;
  items1[2] = jsx2(Tag2, obj22);
  obj17.children = items1;
  const items2 = [, , , ];
  items2[0] = jsxs3(View3, obj17);
  const obj24 = { numberOfLines: 2, style: { color: tmp4.colors.ink2, fontSize: tmp4.font.caption, lineHeight: 18 }, children: arg0.content };
  items2[1] = obj.jsx(tmp.Text, obj24);
  const obj25 = { style: { color: tmp4.colors.ink3, fontSize: tmp4.font.micro }, children: null };
  const obj26 = { time: null };
  const jsx3 = obj.jsx;
  const Text = tmp.Text;
  const date = new Date(arg0.updatedAt);
  obj26.time = date.toLocaleDateString();
  obj25.children = tmp5("knowledge.rules.updated", obj26);
  items2[2] = jsx3(Text, obj25);
  const obj27 = { label: tmp5("common.enabled"), value: arg0.enabled, onValueChange() { /* body not rendered: F10975 */ } };
  items2[3] = obj.jsx(closure_1_7.SwitchRow, obj27);
  obj1.children = items2;
  items[1] = jsxs2(View2, obj1);
  obj23.children = items;
  return jsxs(View, obj23, arg0.id);
}
