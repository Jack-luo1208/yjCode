function style(arg0) {
  const obj = { backgroundColor: closure_2_0.colors.surface, borderRadius: closure_3_14.radius.card, borderWidth: 1, borderColor: null, padding: closure_3_14.space.md, gap: 6, opacity: null };
  const colors = closure_2_0.colors;
  obj.borderColor = closure_1_1 ? colors.brand : colors.line;
  let num = 0.8;
  if (!arg0.pressed) {
    let num2 = 0.7;
    if (closure_1_0.enabled) {
      num2 = 1;
    }
    num = num2;
  }
  obj.opacity = num;
  return obj;
}
