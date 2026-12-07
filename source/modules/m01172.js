module.exports = function f1174(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let normalizeBaseUrl;
  try {
    normalizeBaseUrl = function normalizeBaseUrl() { /* body not rendered: F7548 */ };
  } catch (e) {
    closure_16 = normalizeBaseUrl;
    closure_17 = function readModelIds() { /* body not rendered: F7549 */ };
    closure_18 = function probeProvider() {
  var arg0, arg1, arg2;

  return BUILTIN_58(function anon_2_probeProvider() { /* body not rendered: F9998 */ }, this, arguments);

};
    closure_19 = function ProvidersScreen() {

  let Fragment;
  let arr;
  let arr2;
  let jsx20Result;
  let jsx2Result;
  let jsx8;
  let jsxs6;
  let jsxs6Result;
  let str;
  let tResult1;
  let tResult2;
  let tResult4;
  let tmp10;
  let tmp12;
  let tmp14;
  let tmp17;
  let tmp19;
  let tmp21;
  let tmp23;
  let tmp26;
  let tmp28;
  let tmp29;
  let tmp3;
  let tmp31;
  let tmp5;
  let tmp6;
  let tmp8;
  closure_34 = function resetForm() {

  closure_7("custom");
  closure_9("");
  closure_11("");
  closure_13("");
  closure_15(null);
  closure_16({});
  closure_20("idle");
  closure_21(null);
  closure_23([]);
  closure_25([]);
  closure_27("");
  closure_29("");

};
  closure_35 = function validate() {

  const obj = {};
  if (!closure_8.trim()) {
    obj.name = closure_1("providers.validationName");
  }
  const obj2 = /^https?:\/\/.+/i;
  if (!obj2.test(closure_10.trim())) {
    obj.baseUrl = closure_1("providers.validationUrl");
  }
  if (!closure_12.trim()) {
    const tmp3 = closure_14;
    if (!tmp3) {
      if (closure_32.requiresKey) {
        obj.apiKey = closure_1("providers.validationKey");
      }
    }
  }
  const tmp6 = arg0;
  if (tmp6) {
    if (!obj.baseUrl) {
      if (closure_17.some(function() {
  var arg0;

  let tmp = arg0.id !== closure_14;
  if (tmp) {
    const baseUrl = arg0.baseUrl;
    const str = closure_10.trim();
    tmp = baseUrl === str.replace(/\/+$/, "");
  }
  return tmp;

})) {
        obj.baseUrl = closure_1("providers.duplicate");
      }
    }
  }
  if (arg0) {
    if (closure_24.length >= 0) {
      obj.models = closure_1("providers.modelRequired");
    }
  }
  closure_16(obj);
  return Object.keys(obj).length === 0;

};
  closure_36 = function resolveKey() {

  return BUILTIN_58(function anon_2_resolveKey() { /* body not rendered: F11009 */ }, this, arguments);

};
  const app = closure_3.useApp();
  const theme = app.theme;
  closure_0 = theme;
  const t = app.t;
  closure_1 = t;
  ({ activeProviderId: closure_2, activeModelId: closure_3, setActiveModel: closure_4 } = app);
  closure_5 = closure_2.useRouter();
  const obj = closure_0;
  const state = closure_0.useState("deepseek");
  [tmp3, ] = state;
  const state1 = obj.useState("DeepSeek");
  [tmp5, tmp6] = state1;
  const state2 = obj.useState("https://api.deepseek.com/v1");
  [tmp8, ] = state2;
  const state3 = obj.useState("");
  [tmp10, ] = state3;
  const state4 = obj.useState(null);
  [tmp12, ] = state4;
  const state5 = obj.useState({});
  [tmp14, ] = state5;
  const state6 = obj.useState([]);
  [arr, ] = state6;
  const state7 = obj.useState(null);
  [tmp17, ] = state7;
  const state8 = obj.useState("idle");
  [tmp19, ] = state8;
  const state9 = obj.useState(null);
  [tmp21, ] = state9;
  const state10 = obj.useState([]);
  [tmp23, ] = state10;
  const state11 = obj.useState([]);
  [arr2, ] = state11;
  const state12 = obj.useState("");
  [str, tmp26] = state12;
  const state13 = obj.useState("");
  [tmp28, tmp29] = state13;
  const state14 = obj.useState(null);
  [tmp31, ] = state14;
  const items = [];
  items[0] = tmp3;
  const memo = obj.useMemo(function() { /* body not rendered: F10006 */ }, items);
  closure_32 = memo;
  const items1 = [, ];
  items1[0] = tmp23;
  items1[1] = arr2;
  const memo1 = obj.useMemo(function() {

  const items = [];
  const _Array = Array;
  const _Set = Set;
  HermesBuiltin.applyArguments(closure_24, HermesBuiltin.applyArguments(closure_22, 0));
  const _Set1 = new _Set(items);
  return from(_Set1);

}, items1);
  closure_33 = memo1;
  const items2 = [, ];
  items2[0] = memo1;
  items2[1] = tmp28;
  const memo2 = obj.useMemo(function() {

  const str = closure_28.trim();
  const formatted = str.toLowerCase();
  closure_129_0 = formatted;
  const arr = closure_33;
  if (formatted) {
    return arr.filter(() => {
  var arg0;

  let formatted;
  try {
    formatted = arg0.toLowerCase();
  } catch (e) {
    return formatted.includes(closure_0);
  }

});
  } else {
    return arr;
  }

}, items2);
  const effect = obj.useEffect(function() { /* body not rendered: F10009 */ }, []);
  closure_37 = { ok: "ok", warn: "warn", down: "risk" };
  const obj2 = closure_14;
  const obj1 = { title: t("providers.title"), subtitle: t("providers.subtitle"), onBack() {

  return closure_5.back();

}, children: null };
  const jsxs = closure_14.jsxs;
  const Screen = closure_12.Screen;
  const tmp34 = closure_6;
  const items3 = [, , , , , , ];
  const obj60 = { title: t("providers.templateTitle"), subtitle: t("providers.templateHint"), first: true };
  items3[0] = closure_14.jsx(closure_6.SectionTitle, obj60);
  const tmp35 = closure_1;
  const obj61 = { style: null, children: closure_15.map(function() { /* body not rendered: F10011 */ }) };
  const tmp36 = closure_13;
  const obj62 = { flexDirection: "row", flexWrap: "wrap", gap: closure_13.space.sm };
  obj61.style = obj62;
  items3[1] = closure_14.jsx(closure_1.View, obj61);
  const tmp37 = closure_5;
  const obj63 = { style: { padding: closure_13.space.lg, gap: closure_13.space.md }, children: null };
  let jsxResult = null;
  const jsxs2 = closure_14.jsxs;
  const Card = closure_5.Card;
  if (tmp12) {
    const obj64 = { tone: "info", message: null };
    const jsx = obj2.jsx;
    const Notice = closure_11.Notice;
    obj64.message = t("providers.editingHint");
    jsxResult = jsx(Notice, obj64);
  }
  const items4 = [, , , , , , , , , ];
  items4[0] = jsxResult;
  const tmp40 = closure_8;
  const obj65 = { label: t("providers.name"), value: tmp5, onChangeText: tmp6, placeholder: t("providers.namePlaceholder"), error: tmp14.name, required: true };
  items4[1] = obj2.jsx(closure_8.Field, obj65);
  const obj66 = { label: t("providers.baseUrl"), value: tmp8, onChangeText() {
  var arg0;

  closure_11(arg0);
  closure_20("idle");
  closure_21(null);

}, placeholder: t("providers.baseUrlPlaceholder"), error: tmp14.baseUrl, required: true, keyboardType: "url" };
  items4[2] = obj2.jsx(closure_8.Field, obj66);
  const jsx2 = obj2.jsx;
  if (memo.requiresKey) {
    let tResult;
    const obj67 = { label: null, value: null, onChangeText: null, placeholder: null, error: null, required: null, secureTextEntry: true };
    const Field = tmp40.Field;
    obj67.label = t("providers.apiKey");
    obj67.value = tmp10;
    obj67.onChangeText = function onChangeText() {
  var arg0;

  closure_13(arg0);
  closure_20("idle");
  closure_21(null);

};
    if (tmp12) {
      tResult = t("providers.apiKeyKeepPlaceholder");
    } else {
      tResult = t("providers.apiKeyPlaceholder");
    }
    obj67.placeholder = tResult;
    obj67.error = tmp14.apiKey;
    obj67.required = !tmp12;
    jsx2Result = jsx2(Field, obj67);
  } else {
    const obj68 = { tone: "info", message: null };
    const Notice2 = closure_11.Notice;
    obj68.message = t("providers.keyOptional");
    jsx2Result = jsx2(Notice2, obj68);
  }
  items4[3] = jsx2Result;
  const obj69 = { style: { gap: 4 }, children: null };
  const obj70 = { style: { color: theme.colors.ink3, fontSize: theme.font.micro }, children: null };
  const jsxs3 = obj2.jsxs;
  const View = tmp35.View;
  const jsxs4 = obj2.jsxs;
  const Text = tmp35.Text;
  const items5 = [, , ];
  const obj71 = { path: memo.modelsPath };
  items5[0] = t("providers.modelsPath", obj71);
  items5[1] = " \u00B7 ";
  const obj72 = { path: memo.chatPath };
  items5[2] = t("providers.chatPath", obj72);
  obj70.children = items5;
  const items6 = [, ];
  items6[0] = jsxs4(Text, obj70);
  const obj73 = { style: { color: theme.colors.ink3, fontSize: theme.font.micro }, children: null };
  let str7 = "content-type";
  const jsx3 = obj2.jsx;
  const Text2 = tmp35.Text;
  if (memo.requiresKey) {
    str7 = "authorization, content-type";
  }
  obj73.children = t("providers.headers", { headers: str7 });
  items6[1] = jsx3(Text2, obj73);
  obj69.children = items6;
  items4[4] = jsxs3(View, obj69);
  const obj74 = { style: { flexDirection: "row", gap: tmp36.space.sm }, children: null };
  const tmp44 = closure_9;
  const jsxs5 = obj2.jsxs;
  const View2 = tmp35.View;
  const jsx4 = obj2.jsx;
  const PrimaryButton = closure_9.PrimaryButton;
  if (tmp12) {
    tResult1 = t("providers.update");
  } else {
    tResult1 = t("providers.save");
  }
  const items7 = [, ];
  const obj75 = { label: tResult1, onPress: function handleSave() {

  return BUILTIN_58(function anon_2_handleSave() { /* body not rendered: F11016 */ }, this, arguments);

}, style: { flex: 1 } };
  items7[0] = jsx4(PrimaryButton, obj75);
  const jsx5 = obj2.jsx;
  const PrimaryButton2 = tmp44.PrimaryButton;
  if (tmp19 === "testing") {
    tResult2 = t("providers.testing");
  } else {
    tResult2 = t("providers.fetchModels");
  }
  const obj76 = { label: tResult2, onPress: function handleTest() {

  return BUILTIN_58(function anon_2_handleTest() { /* body not rendered: F11010 */ }, this, arguments);

}, variant: "secondary", loading: tmp19 === "testing", style: { flex: 1 } };
  items7[1] = jsx5(PrimaryButton2, obj76);
  obj74.children = items7;
  items4[5] = jsxs5(View2, obj74);
  let jsx6Result = null;
  if (tmp19 === "ok") {
    let tResult3 = tResult4;
    const jsx6 = obj2.jsx;
    const Notice3 = closure_11.Notice;
    if (tResult4 > null) {
      tResult3 = t("providers.testOk");
    }
    const obj77 = { tone: "ok", message: null };
    obj77.message = tResult3;
    jsx6Result = jsx6(Notice3, obj77);
  }
  items4[6] = jsx6Result;
  let jsx7Result = null;
  if (tmp19 >= "failed") {
    const obj78 = { tone: "risk", title: null, message: null };
    const jsx7 = obj2.jsx;
    const Notice4 = closure_11.Notice;
    obj78.title = t("providers.testFail");
    if (tResult4 > null) {
      tResult4 = t("providers.testNetwork");
    }
    obj78.message = tResult4;
    jsx7Result = jsx7(Notice4, obj78);
  }
  items4[7] = jsx7Result;
  let jsxResult1 = null;
  if (tmp17) {
    const obj79 = { tone: "ok", message: null };
    obj79.message = tmp17;
    jsxResult1 = obj2.jsx(closure_11.Notice, obj79);
  }
  items4[8] = jsxResult1;
  const obj80 = { style: { color: theme.colors.ink3, fontSize: theme.font.micro, lineHeight: 16 }, children: t("providers.localNote") };
  items4[9] = obj2.jsx(tmp35.Text, obj80);
  obj63.children = items4;
  items3[2] = jsxs2(Card, obj63);
  if (memo1.length > 0) {
    let jsx15Result;
    const obj81 = { title: null, subtitle: null, action: null };
    ({ jsxs: jsxs6, Fragment, jsx: jsx8 } = obj2);
    const SectionTitle = tmp34.SectionTitle;
    obj81.title = t("providers.modelsTitle");
    const obj82 = { count: null };
    obj82.count = arr2.length;
    obj81.subtitle = t("providers.modelsHint", obj82);
    const obj83 = { style: null, children: null };
    const obj84 = { flexDirection: "row", gap: null };
    obj84.gap = tmp36.space.md;
    obj83.style = obj84;
    const obj85 = { onPress: null, accessibilityRole: "button", accessibilityLabel: null, style: null, children: null };
    obj85.onPress = function onPress() {

  return closure_25(closure_33);

};
    const jsxs7 = obj2.jsxs;
    const View3 = tmp35.View;
    const jsx9 = obj2.jsx;
    const Pressable = tmp35.Pressable;
    obj85.accessibilityLabel = t("providers.selectAll");
    const obj86 = { minHeight: null, justifyContent: "center" };
    obj86.minHeight = tmp36.MIN_TOUCH;
    obj85.style = obj86;
    const obj87 = { style: null, children: null };
    const obj88 = { color: null, fontSize: null, fontWeight: "700" };
    obj88.color = theme.colors.brand;
    obj88.fontSize = theme.font.caption;
    obj87.style = obj88;
    const jsx10 = obj2.jsx;
    const Text3 = tmp35.Text;
    obj87.children = t("providers.selectAll");
    obj85.children = jsx10(Text3, obj87);
    const items8 = [, ];
    items8[0] = jsx9(Pressable, obj85);
    const obj89 = { onPress: null, accessibilityRole: "button", accessibilityLabel: null, style: null, children: null };
    obj89.onPress = function onPress() {

  return closure_25([]);

};
    const jsx11 = obj2.jsx;
    const Pressable2 = tmp35.Pressable;
    obj89.accessibilityLabel = t("providers.clearAll");
    const obj90 = { minHeight: null, justifyContent: "center" };
    obj90.minHeight = tmp36.MIN_TOUCH;
    obj89.style = obj90;
    const obj91 = { style: null, children: null };
    const obj92 = { color: null, fontSize: null, fontWeight: "700" };
    obj92.color = theme.colors.ink3;
    obj92.fontSize = theme.font.caption;
    obj91.style = obj92;
    const jsx12 = obj2.jsx;
    const Text4 = tmp35.Text;
    obj91.children = t("providers.clearAll");
    obj89.children = jsx12(Text4, obj91);
    items8[1] = jsx11(Pressable2, obj89);
    obj83.children = items8;
    obj81.action = jsxs7(View3, obj83);
    const items9 = [, , ];
    items9[0] = jsx8(SectionTitle, obj81);
    const obj93 = { style: null, children: null };
    const obj94 = { paddingHorizontal: null, paddingVertical: null };
    obj94.paddingHorizontal = tmp36.space.lg;
    obj94.paddingVertical = tmp36.space.md;
    obj93.style = obj94;
    let jsx13Result = null;
    const jsxs8 = obj2.jsxs;
    const Card2 = tmp37.Card;
    if (memo1.length > 0) {
      const obj95 = { value: null, onChangeText: null, placeholder: null, placeholderTextColor: null, accessibilityLabel: null, autoCapitalize: "none", autoCorrect: false, style: null };
      obj95.value = tmp28;
      obj95.onChangeText = tmp29;
      const jsx13 = obj2.jsx;
      const TextInput = tmp35.TextInput;
      obj95.placeholder = t("providers.modelSearchPlaceholder");
      obj95.placeholderTextColor = theme.colors.ink3;
      obj95.accessibilityLabel = t("providers.modelSearchPlaceholder");
      const obj96 = { minHeight: null, borderRadius: null, borderWidth: 1, borderColor: null, backgroundColor: null, color: null, paddingHorizontal: null, fontSize: null, marginBottom: null };
      obj96.minHeight = tmp36.MIN_TOUCH;
      obj96.borderRadius = tmp36.radius.control;
      obj96.borderColor = theme.colors.line;
      obj96.backgroundColor = theme.colors.surface;
      obj96.color = theme.colors.ink;
      obj96.paddingHorizontal = tmp36.space.md;
      obj96.fontSize = theme.font.body;
      obj96.marginBottom = tmp36.space.sm;
      obj95.style = obj96;
      jsx13Result = jsx13(TextInput, obj95);
    }
    const items10 = [, , , , ];
    items10[0] = jsx13Result;
    let jsx14Result = null;
    if (memo1.length > 0) {
      jsx14Result = null;
      if (memo2.length >= 0) {
        const obj97 = { style: null, children: null };
        const obj98 = { color: null, fontSize: null, textAlign: "center", paddingVertical: null };
        obj98.color = theme.colors.ink3;
        obj98.fontSize = theme.font.caption;
        obj98.paddingVertical = tmp36.space.lg;
        obj97.style = obj98;
        const jsx14 = obj2.jsx;
        const Text5 = tmp35.Text;
        obj97.children = t("providers.modelSearchEmpty");
        jsx14Result = jsx14(Text5, obj97);
      }
    }
    items10[1] = jsx14Result;
    if (memo1.length >= 0) {
      const obj99 = { style: null, children: null };
      const obj100 = { color: null, fontSize: null, textAlign: "center", paddingVertical: null };
      obj100.color = theme.colors.ink3;
      obj100.fontSize = theme.font.caption;
      obj100.paddingVertical = tmp36.space.lg;
      obj99.style = obj100;
      const jsx15 = obj2.jsx;
      const Text6 = tmp35.Text;
      obj99.children = t("providers.modelsEmpty");
      jsx15Result = jsx15(Text6, obj99);
    } else {
      jsx15Result = memo2.map(() => { /* body not rendered: F10016 */ });
    }
    items10[2] = jsx15Result;
    function addManualModel() {

  const trimmed = closure_26.trim();
  closure_129_0 = trimmed;
  if (trimmed) {
    if (!closure_22.includes(trimmed)) {
      closure_23(() => {
  var arg0;

  const items = [];
  items[HermesBuiltin.applyArguments(arg0, 0)] = closure_0;
  return items;

});
    }
    if (!closure_24.includes(trimmed)) {
      closure_25(function() {
  var arg0;

  const items = [];
  items[HermesBuiltin.applyArguments(arg0, 0)] = closure_0;
  return items;

});
    }
    closure_27("");
    closure_16(() => { /* body not rendered: F11015 */ });
  }

}
    items10[3] = obj2.jsx(tmp37.Divider, {});
    const obj101 = { style: null, children: null };
    const obj102 = { flexDirection: "row", alignItems: "flex-end", gap: null, paddingVertical: null };
    obj102.gap = tmp36.space.sm;
    obj102.paddingVertical = tmp36.space.md;
    obj101.style = obj102;
    const obj103 = { style: null, children: null };
    obj103.style = { flex: 1 };
    const obj104 = { label: null, value: null, onChangeText: null, placeholder: null };
    const jsxs9 = obj2.jsxs;
    const View4 = tmp35.View;
    const jsx16 = obj2.jsx;
    const View5 = tmp35.View;
    const jsx17 = obj2.jsx;
    const Field2 = tmp40.Field;
    obj104.label = t("providers.manualModel");
    obj104.value = str;
    obj104.onChangeText = tmp26;
    obj104.placeholder = t("providers.manualModelPlaceholder");
    obj103.children = jsx17(Field2, obj104);
    const items11 = [, ];
    items11[0] = jsx16(View5, obj103);
    const obj105 = { label: null, onPress: null, disabled: null, compact: true, style: null };
    const jsx18 = obj2.jsx;
    const PrimaryButton3 = tmp44.PrimaryButton;
    obj105.label = t("common.add");
    obj105.onPress = addManualModel;
    obj105.disabled = !str.trim();
    obj105.style = { marginBottom: 1 };
    items11[1] = jsx18(PrimaryButton3, obj105);
    obj101.children = items11;
    items10[4] = jsxs9(View4, obj101);
    obj93.children = items10;
    items9[1] = jsxs8(Card2, obj93);
    let jsxResult2 = null;
    if (tmp14.models) {
      const obj106 = { tone: "risk", message: null };
      obj106.message = tmp14.models;
      jsxResult2 = obj2.jsx(closure_11.Notice, obj106);
    }
    const obj107 = { children: null };
    items9[2] = jsxResult2;
    obj107.children = items9;
    jsxs6Result = jsxs6(Fragment, obj107);
  } else {
    jsxs6Result = null;
  }
  items3[3] = jsxs6Result;
  const obj108 = { title: t("providers.listTitle") };
  items3[4] = obj2.jsx(tmp34.SectionTitle, obj108);
  if (arr.length >= 0) {
    const obj109 = { style: null, children: null };
    const obj110 = { padding: null };
    obj110.padding = tmp36.space.lg;
    obj109.style = obj110;
    const obj111 = { style: null, children: null };
    const obj112 = { color: null, fontSize: null, textAlign: "center" };
    obj112.color = theme.colors.ink3;
    obj112.fontSize = theme.font.caption;
    obj111.style = obj112;
    const jsx20 = obj2.jsx;
    const Card3 = tmp37.Card;
    const jsx21 = obj2.jsx;
    const Text7 = tmp35.Text;
    obj111.children = t("providers.listEmpty");
    obj109.children = jsx21(Text7, obj111);
    jsx20Result = jsx20(Card3, obj109);
  } else {
    const obj113 = { style: null, children: null };
    const obj114 = { gap: null };
    obj114.gap = tmp36.space.sm;
    obj113.style = obj114;
    const jsx19 = obj2.jsx;
    const View6 = tmp35.View;
    obj113.children = arr.map(() => { /* body not rendered: F10017 */ });
    jsx20Result = jsx19(View6, obj113);
  }
  items3[5] = jsx20Result;
  const obj115 = { visible: tmp31 !== null, title: t("providers.deleteTitle"), message: t("providers.deleteBody"), confirmLabel: t("common.delete"), cancelLabel: t("common.cancel"), destructive: true, onConfirm: null, onCancel() {

  return closure_31(null);

} };
  function confirmDelete() {

  return BUILTIN_58(function anon_2_confirmDelete() { /* body not rendered: F11017 */ }, this, arguments);

}
  obj115.onConfirm = confirmDelete;
  items3[6] = obj2.jsx(closure_10.ConfirmSheet, obj115);
  obj1.children = items3;
  return jsxs(Screen, obj1);

};
    const _Object = Object;
    const _Object2 = Object;
    const obj = { enumerable: true, get: null };
    obj.get = function get() {

  return closure_19;

};
    Object.defineProperty(exports, "default", obj);
    closure_0 = require(50);
    closure_1 = require(300);
    closure_2 = require(599);
    closure_3 = require(1119);
    closure_4 = require(1141);
    closure_5 = require(1161);
    closure_6 = require(1163);
    closure_7 = require(1159);
    closure_8 = require(1166);
    closure_9 = require(1156);
    closure_10 = require(1155);
    closure_11 = require(1157);
    closure_12 = require(1158);
    closure_13 = require(1121);
    closure_14 = require(227);
    const items = [, , , , , ];
    items[0] = { id: "openai", label: "OpenAI", baseUrl: "https://api.openai.com/v1", modelsPath: "/models", chatPath: "/chat/completions", requiresKey: true, apiStyle: "openai" };
    items[1] = { id: "deepseek", label: "DeepSeek", baseUrl: "https://api.deepseek.com/v1", modelsPath: "/models", chatPath: "/chat/completions", requiresKey: true, apiStyle: "openai" };
    items[2] = { id: "moonshot", label: "Moonshot", baseUrl: "https://api.moonshot.cn/v1", modelsPath: "/models", chatPath: "/chat/completions", requiresKey: true, apiStyle: "openai" };
    items[3] = { id: "openrouter", label: "OpenRouter", baseUrl: "https://openrouter.ai/api/v1", modelsPath: "/models", chatPath: "/chat/completions", requiresKey: true, apiStyle: "openai" };
    items[4] = { id: "ollama", label: "Ollama", baseUrl: "http://127.0.0.1:11434", modelsPath: "/api/tags", chatPath: "/api/chat", requiresKey: false, apiStyle: "ollama" };
    items[5] = { id: "custom", label: "", baseUrl: "", modelsPath: "/models", chatPath: "/chat/completions", requiresKey: true, apiStyle: "openai" };
    closure_15 = items;
  }
}
