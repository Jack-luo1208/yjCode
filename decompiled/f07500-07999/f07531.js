function RulesTab() {
  let Fragment;
  let Fragment2;
  let arr;
  let arr2;
  let jsx11;
  let jsx3Result;
  let jsx8;
  let jsxs4Result;
  let jsxs5;
  let tResult;
  let tResult2;
  let tmp11;
  let tmp13;
  let tmp15;
  let tmp17;
  let tmp18;
  let tmp20;
  let tmp22;
  let tmp24;
  let tmp4;
  let tmp6;
  let tmp7;
  let tmp9;
  const app = closure_3.useApp();
  const theme = app.theme;
  closure_0 = theme;
  const t = app.t;
  closure_1 = t;
  const obj = closure_0;
  const state = closure_0.useState([]);
  [arr, ] = state;
  const state1 = obj.useState(false);
  [tmp4, ] = state1;
  const state2 = obj.useState("");
  [tmp6, tmp7] = state2;
  const state3 = obj.useState("");
  [arr2, tmp9] = state3;
  const state4 = obj.useState(null);
  [tmp11, ] = state4;
  const state5 = obj.useState(null);
  [tmp13, ] = state5;
  const state6 = obj.useState(false);
  [tmp15, ] = state6;
  const state7 = obj.useState("");
  [tmp17, tmp18] = state7;
  const state8 = obj.useState(null);
  [tmp20, ] = state8;
  const state9 = obj.useState(null);
  [tmp22, ] = state9;
  const state10 = obj.useState(null);
  [tmp24, ] = state10;
  const obj2 = closure_13;
  const tmp25 = closure_1;
  const obj1 = { style: null, children: null };
  const tmp26 = closure_12;
  const obj39 = { gap: closure_12.space.md };
  obj1.style = obj39;
  let jsxResult = null;
  const jsxs = closure_13.jsxs;
  const View = closure_1.View;
  if (tmp13) {
    const obj40 = { tone: "ok", message: null };
    obj40.message = tmp13;
    jsxResult = obj2.jsx(closure_10.Notice, obj40);
  }
  const items = [, , , , , , ];
  items[0] = jsxResult;
  let jsxResult1 = null;
  if (tmp24) {
    const obj41 = { tone: "risk", title: null, message: null };
    const jsx = obj2.jsx;
    const Notice = closure_10.Notice;
    obj41.title = t("knowledge.rules.scanTitle");
    obj41.message = tmp24;
    jsxResult1 = jsx(Notice, obj41);
  }
  items[1] = jsxResult1;
  const obj42 = { style: { flexDirection: "row", gap: tmp26.space.sm }, children: null };
  const jsxs2 = obj2.jsxs;
  const View2 = tmp25.View;
  const items1 = [, ];
  const obj43 = { label: t("knowledge.rules.add"), onPress() { /* body not rendered: F9952 */ }, style: { flex: 1 } };
  items1[0] = obj2.jsx(closure_8.PrimaryButton, obj43);
  const obj44 = { label: t("knowledge.rules.import"), onPress() { /* body not rendered: F9953 */ }, variant: "secondary", style: { flex: 1 } };
  items1[1] = obj2.jsx(closure_8.PrimaryButton, obj44);
  obj42.children = items1;
  items[2] = jsxs2(View2, obj42);
  if (arr.length >= 0) {
    const obj45 = { style: null, children: null };
    const obj46 = { padding: null };
    obj46.padding = tmp26.space.lg;
    obj45.style = obj46;
    const obj47 = { style: null, children: null };
    const obj48 = { color: null, fontSize: null, textAlign: "center" };
    obj48.color = theme.colors.ink3;
    obj48.fontSize = theme.font.caption;
    obj47.style = obj48;
    const jsx3 = obj2.jsx;
    const Card2 = closure_4.Card;
    const jsx4 = obj2.jsx;
    const Text = tmp25.Text;
    obj47.children = t("knowledge.rules.empty");
    obj45.children = jsx4(Text, obj47);
    jsx3Result = jsx3(Card2, obj45);
  } else {
    const obj49 = { style: null, children: null };
    const obj50 = { paddingHorizontal: null };
    obj50.paddingHorizontal = tmp26.space.lg;
    obj49.style = obj50;
    const jsx2 = obj2.jsx;
    const Card = closure_4.Card;
    obj49.children = arr.map(() => { /* body not rendered: F9954 */ });
    jsx3Result = jsx2(Card, obj49);
  }
  items[3] = jsx3Result;
  const obj51 = { style: { color: theme.colors.ink3, fontSize: theme.font.micro }, children: null };
  function addRule() { /* body not rendered: F9949 */ }
  const jsx5 = obj2.jsx;
  const Text2 = tmp25.Text;
  const obj52 = { count: arr2.length };
  obj51.children = t("knowledge.rules.limit", obj52);
  items[4] = jsx5(Text2, obj51);
  const obj53 = { visible: tmp4, title: t("knowledge.rules.add"), confirmLabel: t("common.save"), onConfirm: addRule, onCancel() { /* body not rendered: F9955 */ }, children: null };
  const jsxs3 = obj2.jsxs;
  const ConfirmSheet = closure_9.ConfirmSheet;
  const items2 = [, ];
  const obj54 = { label: t("knowledge.rules.nameLabel"), value: tmp6, onChangeText: tmp7, placeholder: t("knowledge.rules.namePlaceholder"), required: true };
  items2[0] = obj2.jsx(closure_7.Field, obj54);
  const obj55 = { label: t("knowledge.rules.contentLabel"), value: arr2, onChangeText: tmp9, placeholder: t("knowledge.rules.contentPlaceholder"), hint: null, error: null, multiline: true };
  const jsx6 = obj2.jsx;
  const Field = closure_7.Field;
  const obj56 = { count: arr2.length };
  obj55.hint = t("knowledge.rules.limit", obj56);
  const tmp34 = closure_9;
  obj55.error = tmp11;
  items2[1] = jsx6(Field, obj55);
  obj53.children = items2;
  items[5] = jsxs3(ConfirmSheet, obj53);
  const obj57 = { visible: tmp15, title: null, message: null, confirmLabel: null, onConfirm: null, onCancel: null, children: null };
  const jsx7 = obj2.jsx;
  const ConfirmSheet2 = tmp34.ConfirmSheet;
  if (tmp22) {
    tResult = t("knowledge.rules.planTitle");
  } else {
    tResult = t("knowledge.rules.importTitle");
  }
  obj57.title = tResult;
  let tResult1;
  if (tmp22) {
    tResult1 = t("knowledge.rules.confirmHint");
  }
  obj57.message = tResult1;
  if (tmp22) {
    tResult2 = t("knowledge.rules.confirm");
  } else {
    tResult2 = t("knowledge.rules.planTitle");
  }
  let applyImport = function buildPlan() { /* body not rendered: F9950 */ };
  obj57.confirmLabel = tResult2;
  if (tmp22) {
    applyImport = function applyImport() { /* body not rendered: F9951 */ };
  }
  obj57.onConfirm = applyImport;
  obj57.onCancel = function onCancel() { /* body not rendered: F9956 */ };
  const jsxs4 = obj2.jsxs;
  if (tmp22) {
    const obj58 = { style: null, children: null };
    const obj59 = { gap: null };
    obj59.gap = tmp26.space.sm;
    obj58.style = obj59;
    const obj60 = { tone: "ok", label: null };
    const obj61 = { count: null };
    obj61.count = tmp22.adds.length;
    const View3 = tmp25.View;
    const jsx9 = obj2.jsx;
    const Tag = closure_5.Tag;
    obj60.label = t("knowledge.rules.adds", obj61);
    const items3 = [, , , ];
    items3[0] = jsx9(Tag, obj60);
    const obj62 = { tone: "warn", label: null };
    const obj63 = { count: null };
    obj63.count = tmp22.overwrites.length;
    const jsx10 = obj2.jsx;
    const Tag2 = closure_5.Tag;
    obj62.label = t("knowledge.rules.overwrites", obj63);
    items3[1] = jsx10(Tag2, obj62);
    let jsxs5Result = null;
    const tmp40 = closure_5;
    if (tmp22.rejected.length > 0) {
      const obj64 = { children: null };
      const obj65 = { tone: "risk", label: null };
      const obj66 = { count: null };
      obj66.count = tmp22.rejected.length;
      ({ jsxs: jsxs5, Fragment: Fragment2, jsx: jsx11 } = obj2);
      const Tag3 = tmp40.Tag;
      obj65.label = t("knowledge.rules.rejected", obj66);
      const items4 = [, ];
      items4[0] = jsx11(Tag3, obj65);
      const obj67 = { tone: "risk", title: null, message: null };
      const jsx12 = obj2.jsx;
      const Notice2 = closure_10.Notice;
      obj67.title = t("knowledge.rules.scanTitle");
      const rejected = tmp22.rejected;
      const mapped = rejected.map(() => { /* body not rendered: F9957 */ });
      obj67.message = mapped.join("\n");
      items4[1] = jsx12(Notice2, obj67);
      obj64.children = items4;
      jsxs5Result = jsxs5(Fragment2, obj64);
    }
    items3[2] = jsxs5Result;
    const items5 = [];
    HermesBuiltin.applyArguments(tmp22.overwrites, HermesBuiltin.applyArguments(tmp22.adds, 0));
    items3[3] = items5.map(function() { /* body not rendered: F9958 */ });
    obj58.children = items3;
    jsxs4Result = jsxs4(View3, obj58);
  } else {
    const obj68 = { value: null, onChangeText: null, placeholder: null, placeholderTextColor: null, accessibilityLabel: null, multiline: true, style: null };
    obj68.value = tmp17;
    obj68.onChangeText = tmp18;
    ({ Fragment, jsx: jsx8 } = obj2);
    const TextInput = tmp25.TextInput;
    obj68.placeholder = t("knowledge.rules.importPlaceholder");
    obj68.placeholderTextColor = theme.colors.ink3;
    obj68.accessibilityLabel = t("knowledge.rules.importTitle");
    const colors = theme.colors;
    const obj69 = { minHeight: 150, borderWidth: 1, borderColor: null, borderRadius: null, backgroundColor: null, padding: null, color: null, fontSize: null, textAlignVertical: "top" };
    obj69.borderColor = tmp20 ? colors.risk : colors.line;
    obj69.borderRadius = tmp26.radius.control;
    obj69.backgroundColor = theme.colors.inputBg;
    obj69.padding = tmp26.space.md;
    obj69.color = theme.colors.ink;
    obj69.fontSize = theme.font.caption;
    obj68.style = obj69;
    const items6 = [, ];
    items6[0] = jsx8(TextInput, obj68);
    let jsxResult2 = null;
    if (tmp20) {
      const obj70 = { style: null, children: null };
      const obj71 = { color: null, fontSize: null };
      obj71.color = theme.colors.risk;
      obj71.fontSize = theme.font.caption;
      obj70.style = obj71;
      obj70.children = tmp20;
      jsxResult2 = obj2.jsx(tmp25.Text, obj70);
    }
    const obj72 = { children: null };
    items6[1] = jsxResult2;
    obj72.children = items6;
    jsxs4Result = jsxs4(Fragment, obj72);
  }
  obj57.children = jsxs4Result;
  items[6] = jsx7(ConfirmSheet2, obj57);
  obj1.children = items;
  return jsxs(View, obj1);
}
