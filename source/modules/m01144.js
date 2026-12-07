module.exports = function f1146(global, require, importDefault, importAll, module, exports, dependencyMap) {
  exports.BottomTabs = function BottomTabs() {

  const app = closure_3.useApp();
  const theme = app.theme;
  closure_0 = theme;
  closure_1 = app.t;
  closure_2 = closure_1.useRouter();
  closure_3 = closure_1.usePathname();
  const obj = { accessibilityRole: "tablist", style: null, children: null };
  obj.style = { flexDirection: "row", backgroundColor: theme.colors.tabBg, borderTopWidth: 1, borderTopColor: theme.colors.line, paddingBottom: closure_2.useSafeAreaInsets().bottom };
  const jsx = closure_5.jsx;
  const View = closure_0.View;
  const obj1 = { flexDirection: "row", backgroundColor: theme.colors.tabBg, borderTopWidth: 1, borderTopColor: theme.colors.line, paddingBottom: closure_2.useSafeAreaInsets().bottom };
  obj.children = closure_6.map(() => { /* body not rendered: F9886 */ });
  return jsx(View, obj);

};
  const _module = require(50);
  closure_0 = require(300);
  closure_1 = require(599);
  closure_2 = require(603);
  closure_3 = require(1119);
  closure_4 = require(1121);
  closure_5 = require(227);
  const items = [, , , ];
  items[0] = { route: "/", labelKey: "tab.workbench" };
  items[1] = { route: "/chat", labelKey: "tab.chat" };
  items[2] = { route: "/knowledge", labelKey: "tab.knowledge" };
  items[3] = { route: "/me", labelKey: "tab.me" };
  closure_6 = items;
}
