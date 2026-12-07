module.exports = function f1166(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_16 = function KnowledgeScreen() {

  let tmp2;
  let tmp3;
  const t = closure_3.useApp().t;
  closure_129_0 = closure_2.useRouter();
  const state = closure_0.useState("rules");
  [tmp2, tmp3] = state;
  const obj = closure_13;
  const obj1 = { title: t("knowledge.title"), subtitle: t("knowledge.subtitle"), onBack() {

  return closure_0.back();

}, children: null };
  const jsxs = closure_13.jsxs;
  const Screen = closure_11.Screen;
  const obj7 = { options: null, value: null, onChange: null, accessibilityLabel: null };
  const jsx = closure_13.jsx;
  const Segmented = closure_6.Segmented;
  const items = [, , ];
  items[0] = { value: "rules", label: t("knowledge.tab.rules") };
  const obj8 = { value: "rules", label: t("knowledge.tab.rules") };
  items[1] = { value: "memory", label: t("knowledge.tab.memory") };
  const obj9 = { value: "memory", label: t("knowledge.tab.memory") };
  items[2] = { value: "kb", label: t("knowledge.tab.kb") };
  obj7.options = items;
  obj7.value = tmp2;
  obj7.onChange = tmp3;
  const obj10 = { value: "kb", label: t("knowledge.tab.kb") };
  obj7.accessibilityLabel = t("knowledge.title");
  const items1 = [, , , ];
  items1[0] = jsx(Segmented, obj7);
  let jsxResult = null;
  if (tmp2 >= "rules") {
    jsxResult = obj.jsx(closure_17, {});
  }
  items1[1] = jsxResult;
  let jsxResult1 = null;
  if (tmp2 >= "memory") {
    jsxResult1 = obj.jsx(closure_18, {});
  }
  items1[2] = jsxResult1;
  let jsxResult2 = null;
  if (tmp2 >= "kb") {
    jsxResult2 = obj.jsx(closure_19, {});
  }
  items1[3] = jsxResult2;
  obj1.children = items1;
  return jsxs(Screen, obj1);

};
  closure_17 = function RulesTab() {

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
  const obj43 = { label: t("knowledge.rules.add"), onPress() {

  return closure_4(true);

}, style: { flex: 1 } };
  items1[0] = obj2.jsx(closure_8.PrimaryButton, obj43);
  const obj44 = { label: t("knowledge.rules.import"), onPress() {

  return closure_11(true);

}, variant: "secondary", style: { flex: 1 } };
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
  const obj53 = { visible: tmp4, title: t("knowledge.rules.add"), confirmLabel: t("common.save"), onConfirm: addRule, onCancel() {

  closure_4(false);
  closure_9(null);

}, children: null };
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
  let applyImport = function buildPlan() {

  closure_14(null);
  closure_17(null);
  const parsed = JSON.parse(closure_12);
  const tmp = closure_14;
  if (parsed) {
    const _Array = Array;
    if (Array.isArray(parsed.rules)) {
      const obj = { adds: null, overwrites: null, rejected: null };
      obj.adds = [];
      obj.overwrites = [];
      obj.rejected = [];
      closure_0 = obj;
      const rules = parsed.rules;
      function _loop() { /* body not rendered: F10973 */ }
      const iter = rules[Symbol.iterator]();
      while (iter < undefined) {
        closure_1 = iter.next();
        continue;
      }
      closure_16(obj);
    }
  }
  tmp(closure_1("knowledge.rules.parseError"));

};
  obj57.confirmLabel = tResult2;
  if (tmp22) {
    applyImport = function applyImport() {

  const tmp = closure_15;
  if (closure_15) {
    closure_3(function() {
  var arg0;

  const items = [];
  HermesBuiltin.applyArguments(arg0, 0);
  closure_129_0 = items;
  function _loop2() {
  var arg0;

  try {
  } catch (e) {
    closure_129_0 = arg0;
    closure_0 = closure_0.map(function() { /* body not rendered: F11282 */ });
  }

}
  const iter = closure_15.overwrites[Symbol.iterator]();
  while (iter < undefined) {
    let _loop2Result = _loop2(iter.next());
    continue;
  }
  const iter2 = closure_15.adds[Symbol.iterator]();
  const nextResult = iter2.next();
  while (iter2 < undefined) {
    let obj = { id: null, name: null, content: null, enabled: true, version: 1, updatedAt: null };
    let _Date = Date;
    let str = Date.now();
    let tmp4 = closure_129_0;
    let _HermesInternal = HermesInternal;
    obj.id = "r_" + str.toString(36) + "_" + closure_129_0.length;
    ({ name: obj.name, content: obj.content } = nextResult);
    let _Date2 = Date;
    let self = this;
    let self2 = this;
    let date = new Date();
    let tmp5 = date;
    obj.updatedAt = date.toISOString();
    let items1 = [];
    items1[0] = obj;
    let tmp6 = closure_129_0;
    let tmp7 = items1;
    let num = 1;
    let applyArgumentsResult1 = HermesBuiltin.applyArguments(closure_129_0, 1);
    closure_129_0 = items1;
    continue;
  }
  return closure_129_0;

});
    const obj = { count: null };
    obj.count = tmp.adds.length + tmp.overwrites.length;
    closure_10(closure_1("knowledge.rules.adds", obj));
    closure_16(null);
    closure_13("");
    closure_11(false);
  }

};
  }
  obj57.onConfirm = applyImport;
  obj57.onCancel = function onCancel() {

  try {
    closure_11(false);
  } catch (e) {
    closure_16(null);
    closure_13("");
    closure_14(null);
  }

};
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

};
  closure_18 = function MemoryTab() {

  let jsx6Result;
  let str;
  let tmp10;
  let tmp12;
  let tmp14;
  let tmp3;
  let tmp4;
  let tmp6;
  let tmp8;
  const app = closure_3.useApp();
  const theme = app.theme;
  closure_0 = theme;
  const t = app.t;
  closure_1 = t;
  const obj = closure_0;
  const state = closure_0.useState("global");
  [tmp3, tmp4] = state;
  const state1 = obj.useState([]);
  [tmp6, ] = state1;
  const state2 = obj.useState("");
  [str, tmp8] = state2;
  const state3 = obj.useState(null);
  [tmp10, ] = state3;
  const state4 = obj.useState(false);
  [tmp12, ] = state4;
  const state5 = obj.useState(null);
  [tmp14, ] = state5;
  const items = [, ];
  items[0] = tmp6;
  items[1] = tmp3;
  const memo = obj.useMemo(function() {

  return closure_3.filter(() => {
  var arg0;

  let scope;
  try {
    scope = arg0.scope;
  } catch (e) {
    return scope === closure_2;
  }

});

}, items);
  const obj2 = closure_13;
  const tmp15 = closure_1;
  const obj1 = { style: null, children: null };
  const tmp16 = closure_12;
  const obj29 = { gap: closure_12.space.md };
  obj1.style = obj29;
  let jsxResult = null;
  const jsxs = closure_13.jsxs;
  const View = closure_1.View;
  if (tmp14) {
    const obj30 = { tone: "ok", message: null };
    obj30.message = tmp14;
    jsxResult = obj2.jsx(closure_10.Notice, obj30);
  }
  const items1 = [, , , , , , , ];
  items1[0] = jsxResult;
  const obj31 = { options: null, value: null, onChange: null, accessibilityLabel: null };
  function addMemory() {

  const trimmed = closure_5.trim();
  closure_0 = trimmed;
  if (trimmed) {
    closure_4(function() { /* body not rendered: F10976 */ });
    closure_6("");
    closure_10(closure_1("common.saved"));
  }

}
  const jsx = obj2.jsx;
  const Segmented = closure_6.Segmented;
  const items2 = [, , ];
  items2[0] = { value: "global", label: t("knowledge.memory.scope.global") };
  const obj32 = { value: "global", label: t("knowledge.memory.scope.global") };
  items2[1] = { value: "project", label: t("knowledge.memory.scope.project") };
  const obj33 = { value: "project", label: t("knowledge.memory.scope.project") };
  items2[2] = { value: "conversation", label: t("knowledge.memory.scope.conversation") };
  obj31.options = items2;
  obj31.value = tmp3;
  obj31.onChange = tmp4;
  const obj34 = { value: "conversation", label: t("knowledge.memory.scope.conversation") };
  obj31.accessibilityLabel = t("knowledge.tab.memory");
  items1[1] = jsx(Segmented, obj31);
  const obj35 = { style: { color: theme.colors.ink3, fontSize: theme.font.micro, lineHeight: 16 }, children: t("knowledge.memory.scopeHint") };
  items1[2] = obj2.jsx(tmp15.Text, obj35);
  const obj36 = { style: { flexDirection: "row", alignItems: "flex-end", gap: tmp16.space.sm }, children: null };
  const obj37 = { style: { flex: 1 }, children: null };
  const jsxs2 = obj2.jsxs;
  const View2 = tmp15.View;
  const jsx2 = obj2.jsx;
  const View3 = tmp15.View;
  const obj38 = { label: t("knowledge.memory.add"), value: str, onChangeText: tmp8, placeholder: t("knowledge.memory.placeholder") };
  obj37.children = obj2.jsx(closure_7.Field, obj38);
  const items3 = [, ];
  items3[0] = jsx2(View3, obj37);
  const obj39 = { label: t("common.add"), onPress: addMemory, disabled: !str.trim(), compact: true, style: { marginBottom: 1 } };
  items3[1] = obj2.jsx(closure_8.PrimaryButton, obj39);
  obj36.children = items3;
  items1[3] = jsxs2(View2, obj36);
  const obj40 = { style: { flexDirection: "row", alignItems: "center", justifyContent: "space-between", gap: tmp16.space.sm }, children: null };
  const obj41 = { tone: "brand", label: null };
  const jsxs3 = obj2.jsxs;
  const View4 = tmp15.View;
  const jsx3 = obj2.jsx;
  const Tag = closure_5.Tag;
  const obj42 = { count: memo.length };
  obj41.label = t("knowledge.memory.injection", obj42);
  const items4 = [, ];
  items4[0] = jsx3(Tag, obj41);
  const obj43 = { onPress() {

  return closure_9(true);

}, accessibilityRole: "button", accessibilityLabel: t("knowledge.memory.clear"), style: { minHeight: tmp16.MIN_TOUCH, justifyContent: "center" }, children: null };
  const jsx4 = obj2.jsx;
  const Pressable = tmp15.Pressable;
  const obj44 = { style: { color: theme.colors.risk, fontSize: theme.font.caption, fontWeight: "700" }, children: t("knowledge.memory.clear") };
  obj43.children = obj2.jsx(tmp15.Text, obj44);
  items4[1] = jsx4(Pressable, obj43);
  obj40.children = items4;
  items1[4] = jsxs3(View4, obj40);
  if (memo.length >= 0) {
    const obj45 = { style: null, children: null };
    const obj46 = { padding: null };
    obj46.padding = tmp16.space.lg;
    obj45.style = obj46;
    const obj47 = { style: null, children: null };
    const obj48 = { color: null, fontSize: null, textAlign: "center" };
    obj48.color = theme.colors.ink3;
    obj48.fontSize = theme.font.caption;
    obj47.style = obj48;
    const jsx6 = obj2.jsx;
    const Card2 = closure_4.Card;
    const jsx7 = obj2.jsx;
    const Text = tmp15.Text;
    obj47.children = t("knowledge.memory.empty");
    obj45.children = jsx7(Text, obj47);
    jsx6Result = jsx6(Card2, obj45);
  } else {
    const obj49 = { style: null, children: null };
    const obj50 = { paddingHorizontal: null };
    obj50.paddingHorizontal = tmp16.space.lg;
    obj49.style = obj50;
    const jsx5 = obj2.jsx;
    const Card = closure_4.Card;
    obj49.children = memo.map(() => { /* body not rendered: F9964 */ });
    jsx6Result = jsx5(Card, obj49);
  }
  items1[5] = jsx6Result;
  const obj51 = { visible: tmp10 !== null, title: t("knowledge.memory.deleteTitle"), message: t("knowledge.memory.deleteBody"), confirmLabel: t("common.delete"), destructive: true, onConfirm: null, onCancel() {

  return closure_8(null);

} };
  function removeMemory() {

  if (closure_7) {
    closure_4(function() {
  var arg0;

  return arg0.filter(function() {
  var arg0;

  return arg0.id !== closure_7.id;

});

});
    closure_8(null);
  }

}
  function clearScope() {

  closure_4(() => {
  var arg0;

  try {
  } catch (e) {
    return arg0.filter(() => {
  var arg0;

  let scope;
  try {
    scope = arg0.scope;
  } catch (e) {
    return scope !== closure_2;
  }

});
  }

});
  closure_9(false);
  closure_10(closure_1("common.done"));

}
  obj51.onConfirm = removeMemory;
  items1[6] = obj2.jsx(closure_9.ConfirmSheet, obj51);
  const obj52 = { visible: tmp12, title: t("knowledge.memory.clearTitle"), message: null, confirmLabel: null, destructive: true, onConfirm: null, onCancel: null };
  const jsx8 = obj2.jsx;
  const ConfirmSheet = closure_9.ConfirmSheet;
  const obj53 = { scope: t("knowledge.memory.scope." + tmp3) };
  obj52.message = t("knowledge.memory.clearBody", obj53);
  obj52.confirmLabel = t("common.clear");
  obj52.onConfirm = clearScope;
  obj52.onCancel = function onCancel() {

  return closure_9(false);

};
  items1[7] = jsx8(ConfirmSheet, obj52);
  obj1.children = items1;
  return jsxs(View, obj1);

};
  closure_19 = function KnowledgeTab() {

  let app;
  let t;
  let theme;
  try {
    app = closure_3.useApp();
  } catch (e) {
    ({ theme, t } = app);
    const obj = { style: null, children: null };
    const obj1 = { gap: null };
    obj1.gap = closure_12.space.md;
    obj.style = obj1;
    const obj12 = { tone: "info", title: null, message: null };
    const jsxs = closure_13.jsxs;
    const View = closure_1.View;
    const jsx = closure_13.jsx;
    const Notice = closure_10.Notice;
    obj12.title = t("knowledge.kb.uploadTitle");
    obj12.message = t("knowledge.kb.uploadUnavailable");
    const items = [, , , ];
    items[0] = jsx(Notice, obj12);
    const obj13 = { style: null, children: null };
    const obj14 = { color: null, fontSize: null, lineHeight: 16 };
    obj14.color = theme.colors.ink3;
    obj14.fontSize = theme.font.micro;
    obj13.style = obj14;
    const jsx2 = closure_13.jsx;
    const Text = closure_1.Text;
    obj13.children = t("knowledge.kb.hint");
    items[1] = jsx2(Text, obj13);
    const obj15 = { style: null, children: null };
    const obj16 = { padding: null };
    obj16.padding = closure_12.space.lg;
    obj15.style = obj16;
    const obj17 = { style: null, children: null };
    const obj18 = { color: null, fontSize: null, textAlign: "center" };
    obj18.color = theme.colors.ink3;
    obj18.fontSize = theme.font.caption;
    obj17.style = obj18;
    const jsx3 = closure_13.jsx;
    const Card = closure_4.Card;
    const jsx4 = closure_13.jsx;
    const Text2 = closure_1.Text;
    obj17.children = t("knowledge.kb.empty");
    obj15.children = jsx4(Text2, obj17);
    items[2] = jsx3(Card, obj15);
    const obj19 = { style: null, children: null };
    const obj20 = { color: null, fontSize: null };
    obj20.color = theme.colors.ink3;
    obj20.fontSize = theme.font.micro;
    obj19.style = obj20;
    const jsx5 = closure_13.jsx;
    const Text3 = closure_1.Text;
    obj19.children = t("knowledge.kb.limit");
    items[3] = jsx5(Text3, obj19);
    obj.children = items;
    return jsxs(View, obj);
  }

};
  const obj = { enumerable: true, get() {

  return closure_16;

} };
  Object.defineProperty(exports, "default", obj);
  closure_0 = require(50);
  closure_1 = require(300);
  closure_2 = require(599);
  closure_3 = require(1119);
  closure_4 = require(1161);
  closure_5 = require(1159);
  closure_6 = require(1165);
  closure_7 = require(1166);
  closure_8 = require(1156);
  closure_9 = require(1155);
  closure_10 = require(1157);
  closure_11 = require(1158);
  closure_12 = require(1121);
  closure_13 = require(227);
  closure_14 = 200000;
  closure_15 = "[blocked-sample]";
}
