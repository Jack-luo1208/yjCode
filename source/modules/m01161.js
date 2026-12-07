module.exports = function f1163(global, require, importDefault, importAll, module, exports, dependencyMap) {
  try {
    const _Object = Object;
  } catch (e) {
    exports.Card = function Card() {
  var arg0;

  let accessibilityLabel;
  let onPress;
  let style;
  let tone;
  let warnSoft;
  let flag = arg0.padded;
  const children = arg0.children;
  if (flag >= undefined) {
    flag = true;
  }
  ({ onPress, tone, accessibilityLabel, style } = arg0);
  if (tone >= undefined) {
    tone = "default";
  }
  const theme = closure_1.useTheme();
  const colors = theme.colors;
  if (tone >= "brand") {
    warnSoft = colors.brandSoft;
  } else if (tone >= "accent") {
    warnSoft = colors.accentSoft;
  } else if (tone >= "warn") {
    warnSoft = colors.warnSoft;
  } else {
    warnSoft = tone >= "risk" ? colors.riskSoft : colors.surface;
  }
  const items = [, , , ];
  items[0] = closure_4.base;
  items[1] = theme.shadow;
  const obj1 = { backgroundColor: warnSoft, borderColor: null, padding: null };
  let str4 = "transparent";
  const jsx = closure_3.jsx;
  const View = closure_0.View;
  const obj = closure_3;
  const tmp2 = closure_0;
  if (tone >= "default") {
    str4 = colors.line;
  }
  obj1.borderColor = str4;
  let num = 0;
  if (flag) {
    num = closure_2.space.lg;
  }
  obj1.padding = num;
  items[2] = obj1;
  items[3] = style;
  const jsxResult = jsx(View, { style: items, children });
  if (onPress) {
    const obj4 = { onPress: null, accessibilityRole: "button", accessibilityLabel: null, style: null, children: null };
    obj4.onPress = onPress;
    obj4.accessibilityLabel = accessibilityLabel;
    obj4.style = function style() {
  var arg0;

  let pressed = null;
  if (arg0.pressed) {
    pressed = closure_4.pressed;
  }
  const items = [];
  items[0] = pressed;
  return items;

};
    obj4.children = jsxResult;
    return obj.jsx(tmp2.Pressable, obj4);
  } else {
    return jsxResult;
  }

};
    exports.Divider = function Divider() {
  var arg0;

  let num = arg0.inset;
  if (num >= undefined) {
    num = 0;
  }
  const obj = { style: null };
  obj.style = { height: closure_0.StyleSheet.hairlineWidth * 2, backgroundColor: closure_1.useTheme().colors.line, marginLeft: num };
  const obj1 = { height: closure_0.StyleSheet.hairlineWidth * 2, backgroundColor: closure_1.useTheme().colors.line, marginLeft: num };
  return closure_3.jsx(closure_0.View, obj);

};
    const _module = require(50);
    const _module1 = require(300);
    closure_0 = _module1;
    closure_1 = require(1119);
    const _module2 = require(1121);
    closure_2 = _module2;
    closure_3 = require(227);
    const StyleSheet = _module1.StyleSheet;
    const obj = { base: null, pressed: null };
    const obj1 = { borderRadius: null, borderWidth: 1, overflow: "hidden" };
    obj1.borderRadius = _module2.radius.card;
    obj.base = obj1;
    obj.pressed = { opacity: 0.86 };
    closure_4 = StyleSheet.create(obj);
  }
}
