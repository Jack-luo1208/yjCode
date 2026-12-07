function style(arg0) {
  const size = { width: closure_1_3.MIN_TOUCH, height: closure_1_3.MIN_TOUCH, marginLeft: -closure_1_3.space.md, alignItems: "center", justifyContent: "center", opacity: null };
  let num = 1;
  if (arg0.pressed) {
    num = 0.6;
  }
  size.opacity = num;
  return size;
}
