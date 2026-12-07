function LoadingState(arg0) {
  let t;
  let theme;
  let label = arg0.label;
  const app = closure_1_1.useApp();
  ({ theme, t } = app);
  const obj = closure_1_4;
  const tmp2 = closure_1_0;
  let tResult = label;
  const jsxs = closure_1_4.jsxs;
  const View = closure_1_0.View;
  if (label > null) {
    tResult = t("state.loading");
  }
  const obj1 = { accessibilityRole: "progressbar", accessibilityLabel: tResult, style: null, children: null };
  const obj6 = { alignItems: "center", justifyContent: "center", paddingVertical: closure_1_2.space.xxl, gap: closure_1_2.space.sm };
  obj1.style = obj6;
  const items = [, ];
  const obj7 = { color: theme.colors.brand };
  items[0] = obj.jsx(tmp2.ActivityIndicator, obj7);
  const obj8 = { style: { color: theme.colors.ink3, fontSize: theme.font.caption }, children: null };
  const jsx = obj.jsx;
  const Text = tmp2.Text;
  if (label > null) {
    label = t("state.loading");
  }
  obj8.children = label;
  items[1] = jsx(Text, obj8);
  obj1.children = items;
  return jsxs(View, obj1);
}
