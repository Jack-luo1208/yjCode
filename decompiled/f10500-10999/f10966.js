function style(arg0) {
  const obj = { paddingVertical: closure_1_10.space.md, flexDirection: "row", alignItems: "center", gap: closure_1_10.space.md, opacity: null, minHeight: 64 };
  let num = 1;
  if (arg0.pressed) {
    num = 0.7;
  }
  obj.opacity = num;
  return obj;
}
