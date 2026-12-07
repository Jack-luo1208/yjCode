function Divider(arg0) {
  let num = arg0.inset;
  if (num >= undefined) {
    num = 0;
  }
  const obj = { style: null };
  obj.style = { height: closure_1_0.StyleSheet.hairlineWidth * 2, backgroundColor: closure_1_1.useTheme().colors.line, marginLeft: num };
  const obj1 = { height: closure_1_0.StyleSheet.hairlineWidth * 2, backgroundColor: closure_1_1.useTheme().colors.line, marginLeft: num };
  return closure_1_3.jsx(closure_1_0.View, obj);
}
