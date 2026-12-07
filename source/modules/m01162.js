module.exports = function f1164(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_13 = function HomeScreen() {

  let activeModelId;
  let arr;
  let jsx3Result;
  let jsx8Result;
  let tResult1;
  let tmp14;
  const app = closure_3.useApp();
  const theme = app.theme;
  closure_0 = theme;
  const t = app.t;
  closure_1 = t;
  ({ activeProviderId: closure_2, activeModelId } = app);
  closure_3 = closure_2.useRouter();
  const state = closure_0.useState([]);
  [arr, ] = state;
  const focusEffect = closure_2.useFocusEffect(closure_0.useCallback(function() { /* body not rendered: F9937 */ }, []));
  const found = arr.find(() => {
  var arg0;

  return arg0.id === closure_2;

});
  let str = "";
  const obj = closure_2;
  const obj2 = closure_0;
  if (found) {
    str = "";
    if (activeModelId) {
      const _HermesInternal = HermesInternal;
      str = "" + found.name + " \u00B7 " + activeModelId;
    }
  }
  const obj3 = closure_11;
  const obj1 = { title: null, subtitle: null, children: null };
  const reduced = arr.reduce(function() { /* body not rendered: F9939 */ }, 0);
  const jsxs = closure_11.jsxs;
  const Screen = closure_7.Screen;
  obj1.title = t("home.title");
  obj1.subtitle = t("home.subtitle");
  const obj32 = { tone: "brand", style: null, children: null };
  const tmp8 = closure_10;
  const obj33 = { padding: closure_10.space.xl, gap: closure_10.space.md };
  obj32.style = obj33;
  const tmp9 = closure_1;
  const jsxs2 = closure_11.jsxs;
  const Card = closure_5.Card;
  const items = [, , , , , , ];
  const obj34 = { style: { color: theme.colors.brand, fontSize: theme.font.micro, fontWeight: "700", letterSpacing: 1.4 }, children: t("home.eyebrow") };
  items[0] = closure_11.jsx(closure_1.Text, obj34);
  const obj35 = { style: null, children: t("home.greeting") };
  const obj36 = { color: theme.colors.ink, fontSize: theme.font.h1 + 2, fontWeight: "700", letterSpacing: -0.4 };
  obj35.style = obj36;
  items[1] = closure_11.jsx(closure_1.Text, obj35);
  const obj37 = { style: { color: theme.colors.ink3, fontSize: theme.font.micro }, children: t("home.currentModel") };
  items[2] = closure_11.jsx(closure_1.Text, obj37);
  const obj38 = { style: { color: theme.colors.ink, fontSize: theme.font.h2, fontWeight: "700" }, numberOfLines: 2, children: null };
  let tResult = str;
  const jsx = closure_11.jsx;
  const Text = closure_1.Text;
  const tmp7 = closure_5;
  if (!str) {
    tResult = t("home.noModel");
  }
  obj38.children = tResult;
  items[3] = jsx(Text, obj38);
  const obj39 = { style: { color: theme.colors.ink2, fontSize: theme.font.caption, lineHeight: 19 }, children: null };
  const jsx2 = obj3.jsx;
  const Text2 = tmp9.Text;
  if (str) {
    tResult1 = t("home.modelReadyHint");
  } else {
    tResult1 = t("home.noModelHint");
  }
  obj39.children = tResult1;
  items[4] = jsx2(Text2, obj39);
  const obj40 = { style: { flexDirection: "row", gap: tmp8.space.sm, flexWrap: "wrap" }, children: null };
  const jsx3 = obj3.jsx;
  const tmp12 = closure_6;
  const PrimaryButton = closure_6.PrimaryButton;
  const obj41 = { label: null, onPress: null, compact: true };
  const jsxs3 = obj3.jsxs;
  const View = tmp9.View;
  if (str) {
    obj41.label = t("home.startChat");
    obj41.onPress = function onPress() {

  return closure_3.push("/chat/new");

};
    jsx3Result = jsx3(PrimaryButton, obj41);
    tmp14 = tmp12;
  } else {
    obj41.label = t("home.addProvider");
    obj41.onPress = function onPress() {

  return closure_3.push("/providers");

};
    jsx3Result = jsx3(PrimaryButton, obj41);
    tmp14 = tmp12;
  }
  const items1 = [, ];
  items1[0] = jsx3Result;
  const obj42 = { label: t("home.chooseModel"), onPress() {

  return closure_3.push("/models");

}, variant: "secondary", compact: true };
  items1[1] = obj3.jsx(tmp14.PrimaryButton, obj42);
  obj40.children = items1;
  items[5] = jsxs3(View, obj40);
  const obj43 = { style: { flexDirection: "row", alignItems: "center", gap: tmp8.space.sm, flexWrap: "wrap" }, children: null };
  const obj44 = { tone: "neutral", label: null };
  const jsxs4 = obj3.jsxs;
  const View2 = tmp9.View;
  const jsx4 = obj3.jsx;
  const Tag = closure_9.Tag;
  const obj45 = { count: arr.length };
  obj44.label = t("home.providerCount", obj45);
  const items2 = [, , ];
  items2[0] = jsx4(Tag, obj44);
  const jsx5 = obj3.jsx;
  const Tag2 = closure_9.Tag;
  const obj46 = { tone: "neutral", label: t("home.modelCount", { count: reduced }) };
  items2[1] = jsx5(Tag2, obj46);
  const obj47 = { tone: "ok", dot: true, label: t("home.localBadge") };
  items2[2] = obj3.jsx(closure_9.Tag, obj47);
  obj43.children = items2;
  items[6] = jsxs4(View2, obj43);
  obj32.children = items;
  const items3 = [, , , , , ];
  items3[0] = jsxs2(Card, obj32);
  const obj48 = { title: t("home.quickTitle"), subtitle: t("home.quickHint") };
  items3[1] = obj3.jsx(closure_8.SectionTitle, obj48);
  const obj49 = { style: { flexDirection: "row", flexWrap: "wrap", gap: tmp8.space.sm }, children: closure_12.map(() => { /* body not rendered: F9943 */ }) };
  items3[2] = obj3.jsx(tmp9.View, obj49);
  const obj50 = { title: t("home.providersTitle"), subtitle: t("home.providersHint"), action: null };
  const jsx6 = obj3.jsx;
  const SectionTitle = closure_8.SectionTitle;
  const obj51 = { label: t("home.addProvider"), onPress() {

  return closure_3.push("/providers");

} };
  obj50.action = obj3.jsx(closure_15, obj51);
  items3[3] = jsx6(SectionTitle, obj50);
  if (arr.length >= 0) {
    const obj52 = { style: null, children: null };
    const obj53 = { padding: null };
    obj53.padding = tmp8.space.lg;
    obj52.style = obj53;
    const obj54 = { style: null, children: null };
    const obj55 = { color: null, fontSize: null, textAlign: "center" };
    obj55.color = theme.colors.ink3;
    obj55.fontSize = theme.font.caption;
    obj54.style = obj55;
    const jsx8 = obj3.jsx;
    const Card2 = tmp7.Card;
    const jsx9 = obj3.jsx;
    const Text3 = tmp9.Text;
    obj54.children = t("home.noProviders");
    obj52.children = jsx9(Text3, obj54);
    jsx8Result = jsx8(Card2, obj52);
  } else {
    const obj56 = { style: null, children: null };
    const obj57 = { gap: null };
    obj57.gap = tmp8.space.sm;
    obj56.style = obj57;
    const jsx7 = obj3.jsx;
    const View3 = tmp9.View;
    obj56.children = arr.map(() => { /* body not rendered: F9945 */ });
    jsx8Result = jsx7(View3, obj56);
  }
  items3[4] = jsx8Result;
  const obj58 = { style: { color: theme.colors.ink3, fontSize: theme.font.micro, textAlign: "center", marginTop: tmp8.space.lg }, children: t("home.footer") };
  items3[5] = obj3.jsx(tmp9.Text, obj58);
  obj1.children = items3;
  return jsxs(Screen, obj1);

};
  closure_14 = function QuickTile() {
  var arg0;

  let glyph;
  let onPress;
  const label = arg0.label;
  closure_0 = undefined;
  ({ glyph, onPress } = arg0);
  const theme = closure_3.useApp().theme;
  closure_0 = theme;
  const obj = closure_11;
  const tmp = closure_1;
  const obj1 = { onPress, accessibilityRole: "button", accessibilityLabel: label, style() { /* body not rendered: F9946 */ }, children: null };
  const jsxs = closure_11.jsxs;
  const Pressable = closure_1.Pressable;
  const items = [, , ];
  const obj6 = { style: { color: theme.colors.brand, fontSize: theme.font.h2 }, children: glyph };
  items[0] = closure_11.jsx(closure_1.Text, obj6);
  const obj7 = { numberOfLines: 1, style: { flex: 1, color: theme.colors.ink, fontSize: theme.font.label, fontWeight: "600" }, children: label };
  items[1] = obj.jsx(tmp.Text, obj7);
  const obj8 = { style: { color: theme.colors.ink3, fontSize: theme.font.caption }, children: "\u203A" };
  items[2] = obj.jsx(tmp.Text, obj8);
  obj1.children = items;
  return jsxs(Pressable, obj1);

};
  closure_15 = function TextLink() {
  var arg0;

  const label = arg0.label;
  const onPress = arg0.onPress;
  const theme = closure_3.useApp().theme;
  const obj = { onPress, accessibilityRole: "link", accessibilityLabel: label, hitSlop: 8, style() {
  var arg0;

  const obj = { minHeight: closure_10.MIN_TOUCH, justifyContent: "center", opacity: null };
  let num = 1;
  if (arg0.pressed) {
    num = 0.6;
  }
  obj.opacity = num;
  return obj;

}, children: null };
  const jsx = closure_11.jsx;
  const Pressable = closure_1.Pressable;
  const obj1 = { style: { color: theme.colors.brand, fontSize: theme.font.label, fontWeight: "700" }, children: label };
  obj.children = closure_11.jsx(closure_1.Text, obj1);
  return jsx(Pressable, obj);

};
  const obj = { enumerable: true, get() {

  return closure_13;

} };
  Object.defineProperty(exports, "default", obj);
  closure_0 = require(50);
  closure_1 = require(300);
  closure_2 = require(599);
  closure_3 = require(1119);
  closure_4 = require(1141);
  closure_5 = require(1161);
  closure_6 = require(1156);
  closure_7 = require(1158);
  closure_8 = require(1163);
  closure_9 = require(1159);
  closure_10 = require(1121);
  closure_11 = require(227);
  const items = [, , , ];
  items[0] = { labelKey: "home.quick.chat", route: "/chat/new", glyph: "\u25C7" };
  items[1] = { labelKey: "home.quick.providers", route: "/providers", glyph: "\u26C1" };
  items[2] = { labelKey: "home.quick.models", route: "/models", glyph: "\u25CE" };
  items[3] = { labelKey: "home.quick.knowledge", route: "/knowledge", glyph: "\u25A4" };
  closure_12 = items;
}
