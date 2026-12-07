function ErrorState(arg0) {
  let hint;
  let onRetry;
  let t;
  let theme;
  let title;
  ({ title, hint, onRetry } = arg0);
  const app = closure_1_1.useApp();
  ({ theme, t } = app);
  const tmp2 = closure_1_4;
  const obj = { style: null, children: null };
  const obj1 = { alignItems: "center", paddingVertical: closure_1_2.space.xxl, gap: closure_1_2.space.sm };
  obj.style = obj1;
  const obj8 = { style: { width: 44, height: 44, borderRadius: 22, alignItems: "center", justifyContent: "center", backgroundColor: theme.colors.riskSoft }, children: null };
  const jsxs = closure_1_4.jsxs;
  const View = closure_1_0.View;
  const jsx = closure_1_4.jsx;
  const View2 = closure_1_0.View;
  const obj9 = { style: { color: theme.colors.risk, fontSize: theme.font.h2, fontWeight: "700" }, children: "!" };
  obj8.children = closure_1_4.jsx(closure_1_0.Text, obj9);
  const items = [, , , ];
  items[0] = jsx(View2, obj8);
  const obj10 = { accessibilityRole: "header", style: { color: theme.colors.ink, fontSize: theme.font.body, fontWeight: "700", textAlign: "center" }, children: null };
  const jsx2 = closure_1_4.jsx;
  const Text = closure_1_0.Text;
  const tmp3 = closure_1_0;
  if (title > null) {
    title = t("state.errorTitle");
  }
  obj10.children = title;
  items[1] = jsx2(Text, obj10);
  const obj11 = { style: { color: theme.colors.ink3, fontSize: theme.font.caption, textAlign: "center", lineHeight: 18, maxWidth: 300 }, children: null };
  const jsx3 = tmp2.jsx;
  const Text2 = tmp3.Text;
  if (hint > null) {
    hint = t("state.errorHint");
  }
  obj11.children = hint;
  items[2] = jsx3(Text2, obj11);
  let jsx4Result = null;
  if (onRetry) {
    const obj12 = { label: null, onPress: null, variant: "secondary", compact: true };
    const jsx4 = tmp2.jsx;
    const PrimaryButton = closure_1_3.PrimaryButton;
    obj12.label = t("common.retry");
    obj12.onPress = onRetry;
    jsx4Result = jsx4(PrimaryButton, obj12);
  }
  items[3] = jsx4Result;
  obj.children = items;
  return jsxs(View, obj);
}
