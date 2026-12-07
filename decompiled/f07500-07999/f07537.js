function SwitchRow(arg0) {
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
  const theme = closure_1_1.useApp().theme;
  const obj = closure_1_3;
  const tmp = closure_1_0;
  const obj1 = { flexDirection: "row", alignItems: "center", gap: closure_1_2.space.md, minHeight: closure_1_2.MIN_TOUCH, opacity: null };
  let num = 1;
  const jsxs = closure_1_3.jsxs;
  const View = closure_1_0.View;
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
}
