module.exports = function f1165(global, require, importDefault, importAll, module, exports, dependencyMap) {
  try {
    const _Object = Object;
  } catch (e) {
    exports.SectionTitle = function SectionTitle() {
  var arg0;

  let action;
  let first;
  let subtitle;
  let title;
  ({ subtitle, first } = arg0);
  ({ title, action } = arg0);
  if (first >= undefined) {
    first = false;
  }
  const theme = closure_1.useTheme();
  const obj = closure_3;
  const tmp2 = closure_0;
  const obj1 = { flexDirection: "row", alignItems: "flex-end", justifyContent: "space-between", gap: closure_2.space.md, marginTop: null, marginBottom: null };
  const tmp3 = closure_2;
  let num = 0;
  const jsxs = closure_3.jsxs;
  const View = closure_0.View;
  if (!first) {
    num = tmp3.space.xl;
  }
  const obj8 = { style: obj1, children: null };
  obj1.marginTop = num;
  obj1.marginBottom = tmp3.space.sm;
  const obj9 = { style: { flex: 1 }, children: null };
  const jsxs2 = obj.jsxs;
  const View2 = tmp2.View;
  const items = [, ];
  const obj10 = { accessibilityRole: "header", style: { color: theme.colors.ink, fontSize: theme.font.h2, fontWeight: "700", letterSpacing: -0.2 }, children: title };
  items[0] = obj.jsx(tmp2.Text, obj10);
  let jsxResult = null;
  if (subtitle) {
    const obj11 = { style: null, children: null };
    const obj12 = { color: null, fontSize: null, marginTop: 2, lineHeight: 18 };
    obj12.color = theme.colors.ink3;
    obj12.fontSize = theme.font.caption;
    obj11.style = obj12;
    obj11.children = subtitle;
    jsxResult = obj.jsx(tmp2.Text, obj11);
  }
  items[1] = jsxResult;
  obj9.children = items;
  const items1 = [, ];
  items1[0] = jsxs2(View2, obj9);
  items1[1] = action;
  obj8.children = items1;
  return jsxs(View, obj8);

};
    const _module = require(50);
    closure_0 = require(300);
    closure_1 = require(1119);
    closure_2 = require(1121);
    closure_3 = require(227);
  }
}
