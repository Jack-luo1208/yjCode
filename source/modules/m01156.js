module.exports = function f1158(global, require, importDefault, importAll, module, exports, dependencyMap) {
  try {
    const _Object = Object;
  } catch (e) {
    exports.PrimaryButton = function PrimaryButton() {
  var arg0;

  let accessibilityHint;
  let accessibilityLabel;
  let compact;
  let label;
  let variant;
  ({ label, variant } = arg0);
  const onPress = arg0.onPress;
  if (variant >= undefined) {
    variant = "primary";
  }
  let flag = arg0.disabled;
  if (flag >= undefined) {
    flag = false;
  }
  let flag2 = arg0.loading;
  if (flag2 >= undefined) {
    flag2 = false;
  }
  ({ accessibilityLabel, style: closure_0, compact, accessibilityHint } = arg0);
  if (compact >= undefined) {
    compact = false;
  }
  closure_1 = compact;
  closure_2 = undefined;
  closure_3 = undefined;
  const theme = closure_1.useTheme();
  const colors = theme.colors;
  const tmp2 = { primary: { bg: colors.brand, fg: colors.onBrand, border: colors.brand }, secondary: { bg: colors.surfaceAlt, fg: colors.ink, border: colors.line }, ghost: { bg: "transparent", fg: colors.brand, border: "transparent" }, danger: { bg: colors.riskSoft, fg: colors.risk, border: colors.riskSoft } }[variant];
  closure_2 = tmp2;
  if (!flag) {
    flag = flag2;
  }
  closure_3 = flag;
  const obj2 = closure_3;
  const tmp3 = closure_0;
  const obj1 = { onPress, disabled: flag, accessibilityRole: "button", accessibilityLabel: null, accessibilityHint: null, accessibilityState: null, style: null, children: null };
  const jsxs = closure_3.jsxs;
  const Pressable = closure_0.Pressable;
  if (accessibilityLabel > null) {
    accessibilityLabel = label;
  }
  obj1.accessibilityLabel = accessibilityLabel;
  obj1.accessibilityHint = accessibilityHint;
  obj1.accessibilityState = { disabled: flag, busy: flag2 };
  obj1.style = function style() { /* body not rendered: F9928 */ };
  let jsxResult = null;
  if (flag2) {
    const obj6 = { size: "small", color: null };
    obj6.color = tmp2.fg;
    jsxResult = obj2.jsx(tmp3.ActivityIndicator, obj6);
  }
  const items = [, ];
  items[0] = jsxResult;
  const obj7 = { style: { color: tmp2.fg, fontSize: theme.font.body, fontWeight: "700" }, numberOfLines: 1, children: label };
  items[1] = obj2.jsx(tmp3.Text, obj7);
  obj1.children = items;
  return jsxs(Pressable, obj1);

};
    const _module = require(50);
    closure_0 = require(300);
    closure_1 = require(1119);
    closure_2 = require(1121);
    closure_3 = require(227);
  }
}
