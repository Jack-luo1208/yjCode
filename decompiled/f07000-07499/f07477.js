function BottomTabs() {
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
}
