module.exports = function f1160(global, require, importDefault, importAll, module, exports, dependencyMap) {
  exports.Screen = function Screen() {
  var arg0;

  let children;
  let contentStyle;
  let footer;
  let jsx2Result;
  let onBack;
  let right;
  let scroll;
  let subtitle;
  let title;
  ({ subtitle, onBack, children, scroll } = arg0);
  ({ title, right } = arg0);
  if (scroll >= undefined) {
    scroll = true;
  }
  ({ footer, contentStyle } = arg0);
  const app = closure_2.useApp();
  const theme = app.theme;
  const obj = closure_4;
  const obj1 = { edges: ["top"], style: { flex: 1, backgroundColor: theme.colors.bg }, children: null };
  const tmp3 = closure_0;
  const obj15 = { paddingHorizontal: closure_3.space.xl, paddingTop: null, paddingBottom: null, flexDirection: "row", alignItems: "center", gap: null };
  const tmp4 = closure_3;
  const space = closure_3.space;
  const obj16 = { style: obj15, children: null };
  obj15.paddingTop = onBack ? space.xs : space.md;
  obj15.paddingBottom = tmp4.space.md;
  obj15.gap = tmp4.space.sm;
  let jsxResult = null;
  const jsxs = closure_4.jsxs;
  const SafeAreaView = closure_1.SafeAreaView;
  const jsxs2 = closure_4.jsxs;
  const View = closure_0.View;
  if (onBack) {
    const obj17 = { onPress: null, accessibilityRole: "button", accessibilityLabel: null, hitSlop: 8, style: null, children: null };
    obj17.onPress = onBack;
    const jsx = obj.jsx;
    const Pressable = tmp3.Pressable;
    obj17.accessibilityLabel = tmp2("common.back");
    obj17.style = function style() {
  var arg0;

  const size = { width: closure_3.MIN_TOUCH, height: closure_3.MIN_TOUCH, marginLeft: -closure_3.space.md, alignItems: "center", justifyContent: "center", opacity: null };
  let num = 1;
  if (arg0.pressed) {
    num = 0.6;
  }
  size.opacity = num;
  return size;

};
    const obj18 = { style: null, children: "\u2039" };
    const obj19 = { color: null, fontSize: null, lineHeight: 32, fontWeight: "400" };
    obj19.color = theme.colors.brand;
    obj19.fontSize = theme.font.display;
    obj18.style = obj19;
    obj17.children = obj.jsx(tmp3.Text, obj18);
    jsxResult = jsx(Pressable, obj17);
  }
  const items = [, , ];
  items[0] = jsxResult;
  const obj20 = { style: { flex: 1 }, children: null };
  const jsxs3 = obj.jsxs;
  const View2 = tmp3.View;
  const items1 = [, ];
  const obj21 = { accessibilityRole: "header", numberOfLines: 1, style: { color: theme.colors.ink, fontSize: theme.font.h1, fontWeight: "700", letterSpacing: -0.3 }, children: title };
  items1[0] = obj.jsx(tmp3.Text, obj21);
  let jsxResult1 = null;
  if (subtitle) {
    const obj22 = { style: null, numberOfLines: 2, children: null };
    const obj23 = { color: null, fontSize: null, marginTop: 2, lineHeight: 18 };
    obj23.color = theme.colors.ink3;
    obj23.fontSize = theme.font.caption;
    obj22.style = obj23;
    obj22.children = subtitle;
    jsxResult1 = obj.jsx(tmp3.Text, obj22);
  }
  items1[1] = jsxResult1;
  obj20.children = items1;
  items[1] = jsxs3(View2, obj20);
  items[2] = right;
  obj16.children = items;
  const items2 = [, , ];
  items2[0] = jsxs2(View, obj16);
  const jsx2 = obj.jsx;
  if (scroll) {
    const obj24 = { contentContainerStyle: null, keyboardShouldPersistTaps: "handled", showsVerticalScrollIndicator: false, children: null };
    const obj25 = { paddingHorizontal: null, paddingBottom: 112, gap: null };
    obj25.paddingHorizontal = tmp4.space.xl;
    obj25.gap = tmp4.space.md;
    const items3 = [, ];
    items3[0] = obj25;
    items3[1] = contentStyle;
    obj24.contentContainerStyle = items3;
    obj24.children = children;
    jsx2Result = jsx2(tmp3.ScrollView, obj24);
  } else {
    const obj26 = { style: null, children: null };
    obj26.style = { flex: 1 };
    obj26.children = children;
    jsx2Result = jsx2(tmp3.View, obj26);
  }
  items2[1] = jsx2Result;
  items2[2] = footer;
  obj1.children = items2;
  return jsxs(SafeAreaView, obj1);

};
  const _module = require(50);
  closure_0 = require(300);
  closure_1 = require(603);
  closure_2 = require(1119);
  closure_3 = require(1121);
  closure_4 = require(227);
}
