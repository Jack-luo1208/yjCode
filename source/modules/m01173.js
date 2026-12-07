module.exports = function f1175(global, require, importDefault, importAll, module, exports, dependencyMap) {
  try {
    class SettingsScreen {
      constructor() {
        closure_8 = function wipeData() {

  return BUILTIN_58(function anon_0_wipeData() { /* body not rendered: F11027 */ }, this, arguments);

};
        app = closure_3.useApp();
        ({ theme, t } = app);
        closure_0 = t;
        ({ setAppearance: closure_1, setLang: closure_2, resetPreferences: closure_3 } = app);
        ({ appearance, lang } = app);
        closure_4 = closure_2.useRouter();
        obj = closure_0;
        state = closure_0.useState(false);
        [tmp3, ] = state;
        state1 = obj.useState(false);
        [tmp5, ] = state1;
        state2 = obj.useState(null);
        [tmp7, ] = state2;
        obj2 = closure_13;
        obj1 = { title: t("settings.title"), subtitle: t("settings.subtitle"), onBack() {

  return closure_4.back();

}, children: null };
        jsxs = closure_13.jsxs;
        Screen = closure_11.Screen;
        jsxResult = null;
        if (tmp7) {
          tmp9 = closure_10;
          obj30 = { tone: "ok", message: null };
          obj30.message = tmp7;
          jsxResult = obj2.jsx(closure_10.Notice, obj30);
        }
        items = [, , , , , , , , , , , ];
        items[0] = jsxResult;
        obj31 = { title: t("settings.appearance"), first: true };
        items[1] = obj2.jsx(closure_6.SectionTitle, obj31);
        obj32 = { options: null, value: null, onChange: null, accessibilityLabel: null };
        obj33 = { value: "light", label: t("settings.appearance.light") };
        jsx = obj2.jsx;
        Segmented = closure_7.Segmented;
        items1 = [, , ];
        items1[0] = obj33;
        obj34 = { value: "dark", label: t("settings.appearance.dark") };
        items1[1] = obj34;
        obj35 = { value: "system", label: t("settings.appearance.system") };
        items1[2] = obj35;
        obj32.options = items1;
        obj32.value = appearance;
        obj32.onChange = function onChange() {
  var arg0;

  return closure_1(arg0);

};
        obj32.accessibilityLabel = t("settings.appearance");
        items[2] = jsx(Segmented, obj32);
        obj36 = { title: t("settings.language") };
        items[3] = obj2.jsx(closure_6.SectionTitle, obj36);
        obj37 = { options: null, value: null, onChange: null, accessibilityLabel: null };
        obj38 = { value: "zh-CN", label: t("settings.language.zh") };
        jsx2 = obj2.jsx;
        Segmented2 = closure_7.Segmented;
        items2 = [, ];
        items2[0] = obj38;
        obj39 = { value: "en-US", label: t("settings.language.en") };
        items2[1] = obj39;
        obj37.options = items2;
        obj37.value = lang;
        obj37.onChange = function onChange() {
  var arg0;

  let str = "zh-CN";
  const tmp = closure_2;
  if (arg0 >= "en-US") {
    str = "en-US";
  }
  return tmp(str);

};
        obj37.accessibilityLabel = t("settings.language");
        items[4] = jsx2(Segmented2, obj37);
        obj40 = { title: t("settings.localTitle"), subtitle: t("settings.localHint") };
        items[5] = obj2.jsx(closure_6.SectionTitle, obj40);
        obj41 = { style: null, children: null };
        obj42 = { padding: closure_12.space.lg, gap: closure_12.space.md };
        obj41.style = obj42;
        obj43 = { style: { color: theme.colors.ink2, fontSize: theme.font.caption, lineHeight: 19 }, children: t("settings.localBody") };
        jsxs2 = obj2.jsxs;
        Card = closure_5.Card;
        items3 = [, , ];
        items3[0] = obj2.jsx(closure_1.Text, obj43);
        obj44 = { label: t("settings.manageProviders"), onPress() {

  return closure_4.push("/providers");

}, variant: "secondary" };
        items3[1] = obj2.jsx(closure_8.PrimaryButton, obj44);
        obj45 = { label: t("settings.chooseModel"), onPress() {

  return closure_4.push("/models");

}, variant: "secondary" };
        items3[2] = obj2.jsx(closure_8.PrimaryButton, obj45);
        obj41.children = items3;
        items[6] = jsxs2(Card, obj41);
        obj46 = { title: t("settings.privacyNoteTitle") };
        items[7] = obj2.jsx(closure_6.SectionTitle, obj46);
        obj47 = { style: { padding: closure_12.space.lg, gap: closure_12.space.xs }, children: null };
        obj48 = { style: { color: theme.colors.ink2, fontSize: theme.font.caption, lineHeight: 19 }, children: t("settings.redaction") };
        jsxs3 = obj2.jsxs;
        Card2 = closure_5.Card;
        items4 = [, , ];
        items4[0] = obj2.jsx(closure_1.Text, obj48);
        obj49 = { style: { color: theme.colors.ink3, fontSize: theme.font.micro }, children: t("settings.version") };
        items4[1] = obj2.jsx(closure_1.Text, obj49);
        obj50 = { style: { color: theme.colors.ink3, fontSize: theme.font.micro }, children: t("settings.about") };
        items4[2] = obj2.jsx(closure_1.Text, obj50);
        obj47.children = items4;
        items[8] = jsxs3(Card2, obj47);
        obj51 = { title: t("settings.clearData") };
        items[9] = obj2.jsx(closure_6.SectionTitle, obj51);
        obj52 = { tone: "risk", style: { padding: closure_12.space.lg, gap: closure_12.space.md }, children: null };
        obj53 = { style: { color: theme.colors.ink2, fontSize: theme.font.caption, lineHeight: 19 }, children: t("settings.clearBody") };
        jsxs4 = obj2.jsxs;
        Card3 = closure_5.Card;
        items5 = [, ];
        items5[0] = obj2.jsx(closure_1.Text, obj53);
        obj54 = { label: t("settings.clearData"), onPress() {

  return closure_5(true);

}, variant: "danger" };
        items5[1] = obj2.jsx(closure_8.PrimaryButton, obj54);
        obj52.children = items5;
        items[10] = jsxs4(Card3, obj52);
        obj55 = { visible: tmp3, title: t("settings.clearTitle"), message: t("settings.clearBody"), confirmLabel: t("settings.clearData"), destructive: true, loading: tmp5, onConfirm() {

  closure_8();

}, onCancel() {

  return closure_5(false);

} };
        items[11] = obj2.jsx(closure_9.ConfirmSheet, obj55);
        obj1.children = items;
        return jsxs(Screen, obj1);
      }
    }
  } catch (e) {
    closure_14 = SettingsScreen;
    const _Object = Object;
    class SettingsScreen {
      constructor() {
        closure_8 = function wipeData() { /* body not rendered: F10019 */ };
        app = closure_3.useApp();
        ({ theme, t } = app);
        closure_0 = t;
        ({ setAppearance: closure_1, setLang: closure_2, resetPreferences: closure_3 } = app);
        ({ appearance, lang } = app);
        closure_4 = closure_2.useRouter();
        obj = closure_0;
        state = closure_0.useState(false);
        [tmp3, ] = state;
        state1 = obj.useState(false);
        [tmp5, ] = state1;
        state2 = obj.useState(null);
        [tmp7, ] = state2;
        obj2 = closure_13;
        obj1 = { title: t("settings.title"), subtitle: t("settings.subtitle"), onBack() { /* body not rendered: F10020 */ }, children: null };
        jsxs = closure_13.jsxs;
        Screen = closure_11.Screen;
        jsxResult = null;
        if (tmp7) {
          tmp9 = closure_10;
          obj30 = { tone: "ok", message: null };
          obj30.message = tmp7;
          jsxResult = obj2.jsx(closure_10.Notice, obj30);
        }
        items = [, , , , , , , , , , , ];
        items[0] = jsxResult;
        obj31 = { title: t("settings.appearance"), first: true };
        items[1] = obj2.jsx(closure_6.SectionTitle, obj31);
        obj32 = { options: null, value: null, onChange: null, accessibilityLabel: null };
        obj33 = { value: "light", label: t("settings.appearance.light") };
        jsx = obj2.jsx;
        Segmented = closure_7.Segmented;
        items1 = [, , ];
        items1[0] = obj33;
        obj34 = { value: "dark", label: t("settings.appearance.dark") };
        items1[1] = obj34;
        obj35 = { value: "system", label: t("settings.appearance.system") };
        items1[2] = obj35;
        obj32.options = items1;
        obj32.value = appearance;
        obj32.onChange = function onChange() { /* body not rendered: F10021 */ };
        obj32.accessibilityLabel = t("settings.appearance");
        items[2] = jsx(Segmented, obj32);
        obj36 = { title: t("settings.language") };
        items[3] = obj2.jsx(closure_6.SectionTitle, obj36);
        obj37 = { options: null, value: null, onChange: null, accessibilityLabel: null };
        obj38 = { value: "zh-CN", label: t("settings.language.zh") };
        jsx2 = obj2.jsx;
        Segmented2 = closure_7.Segmented;
        items2 = [, ];
        items2[0] = obj38;
        obj39 = { value: "en-US", label: t("settings.language.en") };
        items2[1] = obj39;
        obj37.options = items2;
        obj37.value = lang;
        obj37.onChange = function onChange() { /* body not rendered: F10022 */ };
        obj37.accessibilityLabel = t("settings.language");
        items[4] = jsx2(Segmented2, obj37);
        obj40 = { title: t("settings.localTitle"), subtitle: t("settings.localHint") };
        items[5] = obj2.jsx(closure_6.SectionTitle, obj40);
        obj41 = { style: null, children: null };
        obj42 = { padding: closure_12.space.lg, gap: closure_12.space.md };
        obj41.style = obj42;
        obj43 = { style: { color: theme.colors.ink2, fontSize: theme.font.caption, lineHeight: 19 }, children: t("settings.localBody") };
        jsxs2 = obj2.jsxs;
        Card = closure_5.Card;
        items3 = [, , ];
        items3[0] = obj2.jsx(closure_1.Text, obj43);
        obj44 = { label: t("settings.manageProviders"), onPress() { /* body not rendered: F10023 */ }, variant: "secondary" };
        items3[1] = obj2.jsx(closure_8.PrimaryButton, obj44);
        obj45 = { label: t("settings.chooseModel"), onPress() { /* body not rendered: F10024 */ }, variant: "secondary" };
        items3[2] = obj2.jsx(closure_8.PrimaryButton, obj45);
        obj41.children = items3;
        items[6] = jsxs2(Card, obj41);
        obj46 = { title: t("settings.privacyNoteTitle") };
        items[7] = obj2.jsx(closure_6.SectionTitle, obj46);
        obj47 = { style: { padding: closure_12.space.lg, gap: closure_12.space.xs }, children: null };
        obj48 = { style: { color: theme.colors.ink2, fontSize: theme.font.caption, lineHeight: 19 }, children: t("settings.redaction") };
        jsxs3 = obj2.jsxs;
        Card2 = closure_5.Card;
        items4 = [, , ];
        items4[0] = obj2.jsx(closure_1.Text, obj48);
        obj49 = { style: { color: theme.colors.ink3, fontSize: theme.font.micro }, children: t("settings.version") };
        items4[1] = obj2.jsx(closure_1.Text, obj49);
        obj50 = { style: { color: theme.colors.ink3, fontSize: theme.font.micro }, children: t("settings.about") };
        items4[2] = obj2.jsx(closure_1.Text, obj50);
        obj47.children = items4;
        items[8] = jsxs3(Card2, obj47);
        obj51 = { title: t("settings.clearData") };
        items[9] = obj2.jsx(closure_6.SectionTitle, obj51);
        obj52 = { tone: "risk", style: { padding: closure_12.space.lg, gap: closure_12.space.md }, children: null };
        obj53 = { style: { color: theme.colors.ink2, fontSize: theme.font.caption, lineHeight: 19 }, children: t("settings.clearBody") };
        jsxs4 = obj2.jsxs;
        Card3 = closure_5.Card;
        items5 = [, ];
        items5[0] = obj2.jsx(closure_1.Text, obj53);
        obj54 = { label: t("settings.clearData"), onPress() { /* body not rendered: F10025 */ }, variant: "danger" };
        items5[1] = obj2.jsx(closure_8.PrimaryButton, obj54);
        obj52.children = items5;
        items[10] = jsxs4(Card3, obj52);
        obj55 = { visible: tmp3, title: t("settings.clearTitle"), message: t("settings.clearBody"), confirmLabel: t("settings.clearData"), destructive: true, loading: tmp5, onConfirm() { /* body not rendered: F10026 */ }, onCancel() { /* body not rendered: F10027 */ } };
        items[11] = obj2.jsx(closure_9.ConfirmSheet, obj55);
        obj1.children = items;
        return jsxs(Screen, obj1);
      }
    }
    const _Object2 = Object;
    const obj = { enumerable: true, get: null };
    obj.get = function get() {

  return closure_14;

};
    Object.defineProperty(exports, "default", obj);
    closure_0 = require(50);
    closure_1 = require(300);
    closure_2 = require(599);
    closure_3 = require(1119);
    closure_4 = require(1141);
    closure_5 = require(1161);
    closure_6 = require(1163);
    closure_7 = require(1165);
    closure_8 = require(1156);
    closure_9 = require(1155);
    closure_10 = require(1157);
    closure_11 = require(1158);
    closure_12 = require(1121);
    closure_13 = require(227);
  }
}
