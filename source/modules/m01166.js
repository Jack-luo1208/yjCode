module.exports = function f1168(global, require, importDefault, importAll, module, exports, dependencyMap) {
  exports.Field = function Field() {
  var arg0;

  let autoCapitalize;
  let error;
  let hint;
  let jsxResult;
  let keyboardType;
  let label;
  let onChangeText;
  let placeholder;
  let required;
  let t;
  let tResult;
  let theme;
  let value;
  ({ label, hint, error, required } = arg0);
  ({ value, onChangeText, placeholder } = arg0);
  if (required >= undefined) {
    required = false;
  }
  let flag = arg0.secureTextEntry;
  if (flag >= undefined) {
    flag = false;
  }
  let flag2 = arg0.multiline;
  if (flag2 >= undefined) {
    flag2 = false;
  }
  let flag3 = arg0.editable;
  if (flag3 >= undefined) {
    flag3 = true;
  }
  ({ autoCapitalize, keyboardType } = arg0);
  if (autoCapitalize >= undefined) {
    autoCapitalize = "none";
  }
  let flag4 = arg0.autoCorrect;
  if (flag4 >= undefined) {
    flag4 = false;
  }
  let str = arg0.autoComplete;
  if (str >= undefined) {
    str = "off";
  }
  let str2 = arg0.textContentType;
  if (str2 >= undefined) {
    str2 = "none";
  }
  let str3 = arg0.importantForAutofill;
  if (str3 >= undefined) {
    str3 = "no";
  }
  let accessibilityLabel = arg0.accessibilityLabel;
  const maxLength = arg0.maxLength;
  const app = closure_1.useApp();
  ({ theme, t } = app);
  const obj = closure_3;
  const tmp2 = closure_0;
  const obj1 = { style: null, children: null };
  const tmp3 = closure_2;
  const obj13 = { gap: closure_2.space.xs };
  obj1.style = obj13;
  const obj14 = { style: { flexDirection: "row", alignItems: "center", gap: 4 }, children: null };
  const jsxs = closure_3.jsxs;
  const View = closure_0.View;
  const jsxs2 = closure_3.jsxs;
  const View2 = closure_0.View;
  const items = [, ];
  const obj15 = { style: { color: theme.colors.ink2, fontSize: theme.font.label, fontWeight: "600" }, children: label };
  items[0] = closure_3.jsx(closure_0.Text, obj15);
  const obj16 = { style: { color: theme.colors.ink3, fontSize: theme.font.micro }, children: null };
  const jsx = closure_3.jsx;
  const Text = closure_0.Text;
  if (required) {
    tResult = t("common.required");
  } else {
    tResult = t("common.optional");
  }
  obj16.children = tResult;
  items[1] = jsx(Text, obj16);
  obj14.children = items;
  const items1 = [, , ];
  items1[0] = jsxs2(View2, obj14);
  const obj17 = { value, onChangeText, placeholder, placeholderTextColor: theme.colors.ink3, secureTextEntry: flag, multiline: flag2, editable: flag3, keyboardType, autoCapitalize, autoCorrect: flag4, autoComplete: str, textContentType: str2, importantForAutofill: str3, maxLength, accessibilityLabel: null, style: null };
  const jsx2 = obj.jsx;
  const TextInput = tmp2.TextInput;
  if (accessibilityLabel > null) {
    accessibilityLabel = label;
  }
  obj17.accessibilityLabel = accessibilityLabel;
  const obj18 = { backgroundColor: theme.colors.inputBg, borderWidth: 1, borderColor: null, borderRadius: tmp3.radius.control, paddingHorizontal: tmp3.space.md, paddingVertical: null, color: theme.colors.ink, fontSize: theme.font.body, minHeight: null, textAlignVertical: null };
  const colors = theme.colors;
  obj18.borderColor = error ? colors.risk : colors.line;
  const space = tmp3.space;
  obj18.paddingVertical = flag2 ? space.md : space.sm;
  let num = 120;
  if (!flag2) {
    num = tmp3.MIN_TOUCH;
  }
  obj18.minHeight = num;
  let str6 = "center";
  if (flag2) {
    str6 = "top";
  }
  obj18.textAlignVertical = str6;
  obj17.style = obj18;
  items1[1] = jsx2(TextInput, obj17);
  if (error) {
    const obj19 = { accessibilityLiveRegion: "polite", style: null, children: null };
    const obj20 = { color: null, fontSize: null };
    obj20.color = theme.colors.risk;
    obj20.fontSize = theme.font.caption;
    obj19.style = obj20;
    obj19.children = error;
    jsxResult = obj.jsx(tmp2.Text, obj19);
  } else {
    jsxResult = null;
    if (hint) {
      const obj21 = { style: null, children: null };
      const obj22 = { color: null, fontSize: null, lineHeight: 16 };
      obj22.color = theme.colors.ink3;
      obj22.fontSize = theme.font.micro;
      obj21.style = obj22;
      obj21.children = hint;
      jsxResult = obj.jsx(tmp2.Text, obj21);
    }
  }
  items1[2] = jsxResult;
  obj1.children = items1;
  return jsxs(View, obj1);

};
  exports.SwitchRow = function SwitchRow() {
  var arg0;

  let description;
  let disabled;
  let label;
  let value;
  ({ label, description, value, disabled } = arg0);
  const onValueChange = arg0.onValueChange;
  if (disabled >= undefined) {
    disabled = false;
  }
  let accessibilityLabel = arg0.accessibilityLabel;
  const theme = closure_1.useApp().theme;
  const obj = closure_3;
  const tmp = closure_0;
  const obj1 = { flexDirection: "row", alignItems: "center", gap: closure_2.space.md, minHeight: closure_2.MIN_TOUCH, opacity: null };
  let num = 1;
  const jsxs = closure_3.jsxs;
  const View = closure_0.View;
  if (disabled) {
    num = 0.55;
  }
  const obj9 = { style: obj1, children: null };
  obj1.opacity = num;
  const obj10 = { style: { flex: 1, gap: 2 }, children: null };
  const jsxs2 = obj.jsxs;
  const View2 = tmp.View;
  const items = [, ];
  const obj11 = { style: { color: theme.colors.ink, fontSize: theme.font.body, fontWeight: "600" }, children: label };
  items[0] = obj.jsx(tmp.Text, obj11);
  let jsxResult = null;
  if (description) {
    const obj12 = { style: null, children: null };
    const obj13 = { color: null, fontSize: null, lineHeight: 16 };
    obj13.color = theme.colors.ink3;
    obj13.fontSize = theme.font.micro;
    obj12.style = obj13;
    obj12.children = description;
    jsxResult = obj.jsx(tmp.Text, obj12);
  }
  items[1] = jsxResult;
  obj10.children = items;
  const items1 = [, ];
  items1[0] = jsxs2(View2, obj10);
  const obj14 = { value, onValueChange, disabled, accessibilityRole: "switch", accessibilityLabel: null, accessibilityState: null, trackColor: null, thumbColor: null };
  const jsx = obj.jsx;
  const Switch = tmp.Switch;
  if (accessibilityLabel > null) {
    accessibilityLabel = label;
  }
  obj14.accessibilityLabel = accessibilityLabel;
  obj14.accessibilityState = { checked: value, disabled };
  obj14.trackColor = { false: theme.colors.lineStrong, true: theme.colors.brand };
  obj14.thumbColor = theme.colors.surface;
  items1[1] = jsx(Switch, obj14);
  obj9.children = items1;
  return jsxs(View, obj9);

};
  const _module = require(50);
  closure_0 = require(300);
  closure_1 = require(1119);
  closure_2 = require(1121);
  closure_3 = require(227);
}
