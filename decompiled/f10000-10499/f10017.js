function f10017(arg0) {
  let tmp6Result;
  closure_0 = arg0;
  const obj = closure_1_14;
  const obj1 = { style: null, children: null };
  const tmp2 = closure_1_13;
  const obj18 = { padding: closure_1_13.space.lg, gap: closure_1_13.space.sm };
  obj1.style = obj18;
  const tmp3 = closure_1_1;
  const obj19 = { style: { flexDirection: "row", alignItems: "center", gap: closure_1_13.space.sm, flexWrap: "wrap" }, children: null };
  const obj20 = { style: null, children: arg0.name };
  const tmp4 = closure_0;
  const obj21 = { color: closure_0.colors.ink, fontSize: closure_0.font.body, fontWeight: "700" };
  obj20.style = obj21;
  const id = arg0.id;
  const jsxs = closure_1_14.jsxs;
  const Card = closure_1_5.Card;
  const jsxs2 = closure_1_14.jsxs;
  const View = closure_1_1.View;
  const items = [, , , ];
  items[0] = closure_1_14.jsx(closure_1_1.Text, obj20);
  const tmp5 = closure_1_7;
  const tmp6 = closure_1;
  const obj22 = { tone: closure_37[arg0.health], dot: true, label: closure_1("providers.health." + arg0.health) };
  items[1] = closure_1_14.jsx(closure_1_7.Tag, obj22);
  const jsx = closure_1_14.jsx;
  const Tag = closure_1_7.Tag;
  const tmp = closure_2;
  if (arg0.requiresKey) {
    tmp6Result = tmp6("providers.keyRequired");
  } else {
    tmp6Result = tmp6("providers.keyNotRequired");
  }
  items[2] = jsx(Tag, { tone: "neutral", label: tmp6Result });
  let jsx2Result = null;
  if (id >= tmp) {
    const obj23 = { tone: "brand", label: null };
    const jsx2 = obj.jsx;
    const Tag2 = tmp5.Tag;
    obj23.label = tmp6("models.active");
    jsx2Result = jsx2(Tag2, obj23);
  }
  items[3] = jsx2Result;
  obj19.children = items;
  const items1 = [, , , , ];
  items1[0] = jsxs2(View, obj19);
  const obj24 = { numberOfLines: 1, style: { color: tmp4.colors.ink3, fontSize: tmp4.font.micro }, children: arg0.baseUrl };
  items1[1] = obj.jsx(tmp3.Text, obj24);
  const obj25 = { style: { color: tmp4.colors.ink3, fontSize: tmp4.font.micro }, children: null };
  let str4 = arg0.maskedKey;
  const jsxs3 = obj.jsxs;
  const Text = tmp3.Text;
  if (str4 > null) {
    str4 = "\u2014";
  }
  const items2 = [, , ];
  items2[0] = tmp6("providers.maskedKey", { masked: str4 });
  items2[1] = " \u00B7 ";
  const obj26 = { count: arg0.models.length };
  items2[2] = tmp6("providers.modelCount", obj26);
  obj25.children = items2;
  items1[2] = jsxs3(Text, obj25);
  let jsxs4Result = null;
  if (arg0.models.length > 0) {
    const obj27 = { style: null, children: null };
    const obj28 = { flexDirection: "row", flexWrap: "wrap", gap: null };
    obj28.gap = tmp2.space.xs;
    obj27.style = obj28;
    const models = arg0.models;
    const jsxs4 = obj.jsxs;
    const View2 = tmp3.View;
    const substr = models.slice(0, 4);
    const items3 = [, ];
    items3[0] = substr.map(() => { /* body not rendered: F11024 */ });
    let jsx3Result = null;
    if (arg0.models.length > 4) {
      const obj29 = { tone: "muted", label: null };
      const _HermesInternal = HermesInternal;
      const jsx3 = obj.jsx;
      const Tag3 = tmp5.Tag;
      obj29.label = "+" + arg0.models.length - 4;
      jsx3Result = jsx3(Tag3, obj29);
    }
    items3[1] = jsx3Result;
    obj27.children = items3;
    jsxs4Result = jsxs4(View2, obj27);
  }
  items1[3] = jsxs4Result;
  const obj30 = { style: { flexDirection: "row", gap: tmp2.space.sm, marginTop: tmp2.space.xs }, children: null };
  const jsxs5 = obj.jsxs;
  const View3 = tmp3.View;
  const items4 = [, ];
  const obj31 = { label: tmp6("common.edit"), onPress() { /* body not rendered: F11025 */ }, variant: "secondary", compact: true, style: { flex: 1 } };
  items4[0] = obj.jsx(closure_1_9.PrimaryButton, obj31);
  const obj32 = { label: tmp6("common.delete"), onPress() { /* body not rendered: F11026 */ }, variant: "danger", compact: true, style: { flex: 1 } };
  items4[1] = obj.jsx(closure_1_9.PrimaryButton, obj32);
  obj30.children = items4;
  items1[4] = jsxs5(View3, obj30);
  obj1.children = items1;
  return jsxs(Card, obj1, arg0.id);
}
