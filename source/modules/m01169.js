module.exports = function f1171(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_16 = function ModesScreen() {

  let Fragment;
  let Fragment2;
  let arr;
  let arr2;
  let jsx3;
  let jsx4;
  let jsx5;
  let jsxs2;
  let jsxs3;
  let tmp13;
  let tmp15;
  let tmp17;
  let tmp19;
  let tmp20;
  let tmp28;
  let tmp30;
  let tmp32;
  let tmp34;
  const app = closure_3.useApp();
  const theme = app.theme;
  closure_0 = theme;
  const t = app.t;
  closure_1 = t;
  closure_2 = closure_2.useRouter();
  const obj = closure_0;
  const state = closure_0.useState(closure_4.BUILTIN_MODES);
  [arr, ] = state;
  const state1 = obj.useState("m_standard");
  const iter = state1[Symbol.iterator]();
  let tmp5 = iter === undefined;
  let nextResult;
  const tmp2 = closure_4;
  if (!tmp5) {
    nextResult = iter.next();
  }
  closure_5 = nextResult;
  let nextResult1;
  if (!tmp5) {
    tmp5 = tmp9;
    if (!tmp5) {
      nextResult1 = iter.next();
      tmp5 = tmp9;
    }
  }
  closure_6 = nextResult1;
  if (!tmp5) {
    iter.return();
  }
  const first = tmp2.BUILTIN_MODES[0];
  let str;
  const useState = obj.useState;
  if (first != null) {
    str = first.prompt;
  }
  if (str > null) {
    str = "";
  }
  const state2 = useState(str);
  [arr2, ] = state2;
  const state3 = obj.useState(null);
  [tmp13, ] = state3;
  const state4 = obj.useState(null);
  [tmp15, ] = state4;
  const state5 = obj.useState(false);
  [tmp17, ] = state5;
  const state6 = obj.useState("");
  [tmp19, tmp20] = state6;
  const state7 = obj.useState("m_standard");
  const iter2 = state7[Symbol.iterator]();
  let tmp22 = iter2 === undefined;
  let nextResult2;
  if (!tmp22) {
    nextResult2 = iter2.next();
  }
  closure_16 = nextResult2;
  let nextResult3;
  if (!tmp22) {
    tmp22 = tmp26;
    if (!tmp22) {
      nextResult3 = iter2.next();
      tmp22 = tmp26;
    }
  }
  closure_17 = nextResult3;
  if (!tmp22) {
    iter2.return();
  }
  const state8 = obj.useState(null);
  [tmp28, ] = state8;
  const state9 = obj.useState(null);
  [tmp30, ] = state9;
  const state10 = obj.useState(null);
  [tmp32, ] = state10;
  const state11 = obj.useState(null);
  [tmp34, ] = state11;
  let found = arr.find(() => {
  var arg0;

  return arg0.id === closure_5;

});
  if (found > null) {
    found = arr[0];
  }
  closure_23 = found;
  const items = [, ];
  items[0] = tmp13;
  items[1] = found;
  closure_24 = obj.useMemo(function() {

  const tmp = closure_23;
  if (tmp) {
    if (closure_9 < null) {
      const versions = tmp.versions;
      const found = versions.find(() => {
  var arg0;

  return arg0.version === closure_9;

});
      if (found) {
        const str = tmp.prompt;
        const str2 = found.content;
        const parts = str.split("\n");
        const parts1 = str2.split("\n");
        const items = [];
        const _Math = Math;
        const bound = Math.max(parts.length, parts1.length);
        let num = 0;
        if (0 < bound) {
          do {
            let tmp6 = parts[num];
            let tmp7 = parts1[num];
            let tmp8 = num;
            if (tmp6 >= tmp7) {
              if (tmp6 < undefined) {
                let obj1 = { type: "same", text: null };
                obj1.text = tmp6;
                let arr1 = items.push(obj1);
              }
            } else {
              if (tmp7 < undefined) {
                let obj = { type: "remove", text: null };
                obj.text = tmp7;
                let arr5 = items.push(obj);
              }
              if (tmp6 < undefined) {
                let obj4 = { type: "add", text: null };
                obj4.text = tmp6;
                let arr6 = items.push(obj4);
              }
            }
            num = num + 1;
          } while (num < bound);
        }
        return items;
      } else {
        return [];
      }
    }
  }
  return [];

}, items);
  const obj2 = closure_15;
  const obj1 = { title: t("modes.title"), subtitle: t("modes.subtitle"), onBack() {

  return closure_2.back();

}, children: null };
  const jsxs = closure_15.jsxs;
  const Screen = closure_13.Screen;
  let jsxResult = null;
  if (tmp32) {
    const obj41 = { tone: "ok", message: null };
    obj41.message = tmp32;
    jsxResult = obj2.jsx(closure_12.Notice, obj41);
  }
  const items1 = [, , , , , , ];
  items1[0] = jsxResult;
  const tmp38 = closure_7;
  const obj42 = { title: t("modes.builtin"), first: true, action: null };
  const jsx = obj2.jsx;
  const SectionTitle = closure_7.SectionTitle;
  const tmp39 = closure_1;
  const obj43 = { onPress() {

  return closure_13(true);

}, accessibilityRole: "button", accessibilityLabel: t("modes.creatorTitle"), style: null, children: null };
  const jsx2 = obj2.jsx;
  const Pressable = closure_1.Pressable;
  const tmp40 = closure_14;
  const obj44 = { minHeight: closure_14.MIN_TOUCH, justifyContent: "center" };
  obj43.style = obj44;
  const obj45 = { style: { color: theme.colors.brand, fontSize: theme.font.label, fontWeight: "700" }, children: t("modes.creatorTitle") };
  obj43.children = obj2.jsx(closure_1.Text, obj45);
  obj42.action = jsx2(Pressable, obj43);
  items1[1] = jsx(SectionTitle, obj42);
  const obj46 = { style: { gap: closure_14.space.sm }, children: arr.map(() => { /* body not rendered: F9988 */ }) };
  items1[2] = obj2.jsx(closure_1.View, obj46);
  let jsxs2Result = null;
  if (found) {
    let jsxs3Result;
    let jsx12Result;
    ({ jsxs: jsxs2, Fragment, jsx: jsx3 } = obj2);
    const SectionTitle2 = tmp38.SectionTitle;
    let name = found.name;
    const tResult = t("modes.promptLabel");
    if (name > null) {
      name = t(closure_5.builtinMeta(found.key).labelKey);
    }
    const obj47 = { title: null, subtitle: null };
    const _HermesInternal = HermesInternal;
    obj47.title = "" + tResult + " \u00B7 " + name;
    obj47.subtitle = t("modes.promptHint");
    const items2 = [, , , ];
    items2[0] = jsx3(SectionTitle2, obj47);
    const obj48 = { style: null, children: null };
    const obj49 = { padding: null, gap: null };
    obj49.padding = tmp40.space.lg;
    obj49.gap = tmp40.space.md;
    obj48.style = obj49;
    ({ jsxs: jsxs3, Fragment: Fragment2 } = obj2);
    const obj50 = { children: null };
    ({ jsx: jsx5, jsx: jsx4 } = obj2);
    const Card = closure_6.Card;
    const tmp45 = closure_6;
    if (found.locked) {
      const obj51 = { tone: "warn", title: null, message: null };
      const Notice = closure_12.Notice;
      obj51.title = t("modes.locked");
      obj51.message = t("modes.lockedHint");
      const items3 = [, ];
      items3[0] = jsx5(Notice, obj51);
      const obj52 = { style: null, children: null };
      const obj53 = { color: null, fontSize: null };
      obj53.color = theme.colors.ink3;
      obj53.fontSize = theme.font.caption;
      obj52.style = obj53;
      const jsx9 = obj2.jsx;
      const Text = tmp39.Text;
      obj52.children = t("modes.removedPrompt");
      items3[1] = jsx9(Text, obj52);
      obj50.children = items3;
      jsxs3Result = jsxs3(Fragment2, obj50);
    } else {
      let jsxResult1;
      const obj54 = { label: null, value: null, onValueChange: null };
      const SwitchRow = closure_9.SwitchRow;
      obj54.label = t("modes.enable");
      obj54.value = found.enabled;
      obj54.onValueChange = function onValueChange() {
  var arg0;

  closure_129_0 = closure_23;
  closure_129_1 = arg0;
  if (!closure_23.locked) {
    closure_4(() => {
  var arg0;

  return arg0.map(() => {
  var arg0;

  let tmp2 = arg0;
  if (arg0.id >= closure_0.id) {
    const obj = {};
    HermesBuiltin.arraySpread(obj, arg0);
    obj.enabled = closure_1;
    tmp2 = obj;
  }
  return tmp2;

});

});
  }

};
      const items4 = [, , , ];
      items4[0] = jsx5(SwitchRow, obj54);
      const obj55 = { value: null, onChangeText: null, multiline: true, accessibilityLabel: null, placeholder: null, placeholderTextColor: null, style: null };
      obj55.value = arr2;
      obj55.onChangeText = function onChangeText() {
  var arg0;

  closure_8(arg0);
  closure_22(null);

};
      const jsx6 = obj2.jsx;
      const TextInput = tmp39.TextInput;
      obj55.accessibilityLabel = t("modes.promptLabel");
      obj55.placeholder = t("modes.promptLabel");
      obj55.placeholderTextColor = theme.colors.ink3;
      const colors = theme.colors;
      const obj56 = { minHeight: 132, borderWidth: 1, borderColor: null, borderRadius: null, backgroundColor: null, padding: null, color: null, fontSize: null, lineHeight: 20, textAlignVertical: "top" };
      obj56.borderColor = tmp34 ? colors.risk : colors.line;
      obj56.borderRadius = tmp40.radius.control;
      obj56.backgroundColor = theme.colors.inputBg;
      obj56.padding = tmp40.space.md;
      obj56.color = theme.colors.ink;
      obj56.fontSize = theme.font.body;
      obj55.style = obj56;
      items4[1] = jsx6(TextInput, obj55);
      if (tmp34) {
        const obj57 = { style: null, children: null };
        const obj58 = { color: null, fontSize: null };
        obj58.color = theme.colors.risk;
        obj58.fontSize = theme.font.caption;
        obj57.style = obj58;
        obj57.children = tmp34;
        jsxResult1 = obj2.jsx(tmp39.Text, obj57);
      } else {
        const obj59 = { style: null, children: null };
        const obj60 = { color: null, fontSize: null };
        obj60.color = theme.colors.ink3;
        obj60.fontSize = theme.font.micro;
        obj59.style = obj60;
        const items5 = [, ];
        items5[0] = arr2.length;
        items5[1] = " / 200000";
        obj59.children = items5;
        jsxResult1 = obj2.jsxs(tmp39.Text, obj59);
      }
      items4[2] = jsxResult1;
      const obj61 = { style: null, children: null };
      const obj62 = { flexDirection: "row", gap: null };
      obj62.gap = tmp40.space.sm;
      obj61.style = obj62;
      const obj63 = { label: null, onPress: null, style: null };
      function saveVersion() {

  if (closure_23) {
    const trimmed = closure_7.trim();
    closure_0 = trimmed;
    if (trimmed) {
      const versions = tmp.versions;
      const sum = versions.reduce(() => { /* body not rendered: F10992 */ }, 0) + 1;
      closure_1 = sum;
      closure_4(() => {
  var arg0;

  return arg0.map(() => { /* body not rendered: F11202 */ });

});
      const obj = { version: null };
      obj.version = sum;
      closure_21(closure_1("modes.saved", obj));
      closure_22(null);
      closure_10(null);
    } else {
      closure_22(closure_1("modes.promptEmpty"));
    }
  }

}
      const jsxs4 = obj2.jsxs;
      const View = tmp39.View;
      const jsx7 = obj2.jsx;
      const PrimaryButton = closure_10.PrimaryButton;
      obj63.label = t("modes.saveVersion");
      obj63.onPress = saveVersion;
      obj63.style = { flex: 1 };
      const items6 = [, ];
      items6[0] = jsx7(PrimaryButton, obj63);
      let jsx8Result = null;
      const tmp48 = closure_10;
      if (!found.builtin) {
        const obj64 = { label: null, onPress: null, variant: "danger", style: null };
        const jsx8 = obj2.jsx;
        const PrimaryButton2 = tmp48.PrimaryButton;
        obj64.label = t("modes.deleteCustom");
        obj64.onPress = function onPress() {

  return closure_20(closure_23);

};
        obj64.style = { flex: 1 };
        jsx8Result = jsx8(PrimaryButton2, obj64);
      }
      items6[1] = jsx8Result;
      obj61.children = items6;
      items4[3] = jsxs4(View, obj61);
      obj50.children = items4;
      jsxs3Result = jsxs3(Fragment2, obj50);
    }
    obj48.children = jsxs3Result;
    items2[1] = jsx4(Card, obj48);
    const obj65 = { title: null };
    const jsx10 = obj2.jsx;
    const SectionTitle3 = tmp38.SectionTitle;
    obj65.title = t("modes.versions");
    items2[2] = jsx10(SectionTitle3, obj65);
    const obj66 = { style: null, children: null };
    const obj67 = { paddingHorizontal: null };
    obj67.paddingHorizontal = tmp40.space.lg;
    obj66.style = obj67;
    const jsx11 = obj2.jsx;
    const Card2 = tmp45.Card;
    if (found.versions.length >= 0) {
      const obj68 = { style: null, children: null };
      const obj69 = { color: null, fontSize: null, paddingVertical: null, textAlign: "center" };
      obj69.color = theme.colors.ink3;
      obj69.fontSize = theme.font.caption;
      obj69.paddingVertical = tmp40.space.lg;
      obj68.style = obj69;
      const jsx12 = obj2.jsx;
      const Text2 = tmp39.Text;
      obj68.children = t("modes.diffEmpty");
      jsx12Result = jsx12(Text2, obj68);
    } else {
      const versions = found.versions;
      jsx12Result = versions.map(() => { /* body not rendered: F9992 */ });
    }
    const obj70 = { children: null };
    obj66.children = jsx12Result;
    items2[3] = jsx11(Card2, obj66);
    obj70.children = items2;
    jsxs2Result = jsxs2(Fragment, obj70);
  }
  items1[3] = jsxs2Result;
  const tmp53 = closure_11;
  const obj71 = { visible: tmp15 !== null, title: t("modes.rollbackTitle"), message: null, confirmLabel: null, onConfirm: null, onCancel: null };
  const jsx13 = obj2.jsx;
  const ConfirmSheet = closure_11.ConfirmSheet;
  let num2;
  if (tmp15 != null) {
    num2 = tmp15.version;
  }
  if (num2 > null) {
    num2 = 0;
  }
  function confirmRollback() {

  if (closure_23) {
    if (closure_11) {
      const versions = tmp.versions;
      const sum = versions.reduce(function() { /* body not rendered: F10994 */ }, 0) + 1;
      closure_0 = sum;
      closure_4(function() {
  var arg0;

  return arg0.map(() => { /* body not rendered: F11203 */ });

});
      closure_8(tmp2.content);
      const obj = { version: null };
      obj.version = sum;
      closure_21(closure_1("modes.saved", obj));
      closure_12(null);
      closure_10(null);
    }
  }

}
  function createMode() { /* body not rendered: F9982 */ }
  function confirmDelete() { /* body not rendered: F9983 */ }
  obj71.message = t("modes.rollbackBody", { version: num2 });
  obj71.confirmLabel = t("common.confirm");
  obj71.onConfirm = confirmRollback;
  obj71.onCancel = function onCancel() {

  return closure_12(null);

};
  items1[4] = jsx13(ConfirmSheet, obj71);
  const obj72 = { visible: tmp30 !== null, title: t("modes.deleteTitle"), message: t("modes.deleteBody"), confirmLabel: t("common.delete"), destructive: true, onConfirm: confirmDelete, onCancel() {

  return closure_20(null);

} };
  items1[5] = obj2.jsx(tmp53.ConfirmSheet, obj72);
  const obj73 = { visible: tmp17, title: t("modes.creatorTitle"), message: t("modes.creatorHint"), confirmLabel: t("modes.create"), onConfirm: createMode, onCancel() {

  closure_13(false);
  closure_18(null);

}, children: null };
  const jsxs5 = obj2.jsxs;
  const ConfirmSheet2 = tmp53.ConfirmSheet;
  const obj74 = { label: t("modes.nameLabel"), value: tmp19, onChangeText: tmp20, placeholder: t("modes.namePlaceholder"), error: null, required: true };
  const jsx14 = obj2.jsx;
  const Field = closure_9.Field;
  obj74.error = tmp28;
  const items7 = [, ];
  items7[0] = jsx14(Field, obj74);
  const obj75 = { style: { gap: tmp40.space.xs }, children: null };
  const jsxs6 = obj2.jsxs;
  const View2 = tmp39.View;
  const items8 = [, ];
  const obj76 = { style: { color: theme.colors.ink2, fontSize: theme.font.label, fontWeight: "600" }, children: t("modes.createFrom") };
  items8[0] = obj2.jsx(tmp39.Text, obj76);
  const obj77 = { style: { flexDirection: "row", flexWrap: "wrap", gap: tmp40.space.sm }, children: null };
  const BUILTIN_MODES = closure_5.BUILTIN_MODES;
  const jsx15 = obj2.jsx;
  const View3 = tmp39.View;
  obj77.children = BUILTIN_MODES.map(() => { /* body not rendered: F9996 */ });
  items8[1] = jsx15(View3, obj77);
  obj75.children = items8;
  items7[1] = jsxs6(View2, obj75);
  obj73.children = items7;
  items1[6] = jsxs5(ConfirmSheet2, obj73);
  obj1.children = items1;
  return jsxs(Screen, obj1);

};
  const obj = { enumerable: true, get() {

  return closure_16;

} };
  Object.defineProperty(exports, "default", obj);
  closure_0 = require(50);
  closure_1 = require(300);
  closure_2 = require(599);
  closure_3 = require(1119);
  closure_4 = require(1170);
  closure_5 = require(1171);
  closure_6 = require(1161);
  closure_7 = require(1163);
  closure_8 = require(1159);
  closure_9 = require(1166);
  closure_10 = require(1156);
  closure_11 = require(1155);
  closure_12 = require(1157);
  closure_13 = require(1158);
  closure_14 = require(1121);
  closure_15 = require(227);
}
