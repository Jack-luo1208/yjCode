module.exports = function f1167(global, require, importDefault, importAll, module, exports, dependencyMap) {
  try {
    const _Object = Object;
  } catch (e) {
    exports.Segmented = function Segmented() {
  var arg0;

  let options;
  ({ options, value: closure_0, onChange: closure_1 } = arg0);
  closure_2 = undefined;
  const accessibilityLabel = arg0.accessibilityLabel;
  const theme = closure_1.useApp().theme;
  closure_2 = theme;
  const obj = { accessibilityRole: "tablist", accessibilityLabel, style: null, children: options.map(() => { /* body not rendered: F9967 */ }) };
  const obj1 = { flexDirection: "row", backgroundColor: theme.colors.surfaceAlt, borderRadius: closure_2.radius.control, padding: 3, gap: 3, minHeight: closure_2.MIN_TOUCH };
  obj.style = obj1;
  return closure_3.jsx(closure_0.View, obj);

};
    const _module = require(50);
    closure_0 = require(300);
    closure_1 = require(1119);
    closure_2 = require(1121);
    closure_3 = require(227);
  }
}
