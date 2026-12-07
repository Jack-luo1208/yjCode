function style(arg0) {
  const obj = { flex: 1, minHeight: 56, alignItems: "center", justifyContent: "center", paddingTop: closure_1_4.space.sm, paddingBottom: closure_1_4.space.sm, gap: 5, opacity: null };
  let num = 1;
  if (arg0.pressed) {
    num = 0.65;
  }
  obj.opacity = num;
  return obj;
}
