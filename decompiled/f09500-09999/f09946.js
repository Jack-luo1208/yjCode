function style(arg0) {
  const obj = { width: "48.5%", minHeight: 64, borderRadius: closure_2_10.radius.card, borderWidth: 1, borderColor: closure_1_0.colors.line, backgroundColor: closure_1_0.colors.surface, paddingHorizontal: closure_2_10.space.md, paddingVertical: closure_2_10.space.md, flexDirection: "row", alignItems: "center", gap: closure_2_10.space.sm, opacity: null };
  let num = 1;
  if (arg0.pressed) {
    num = 0.75;
  }
  obj.opacity = num;
  return obj;
}
