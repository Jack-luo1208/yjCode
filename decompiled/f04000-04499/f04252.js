function useAndroidRippleForView(arg0, arg1) {
  let obj = arg0;
  closure_0 = arg1;
  if (arg0 > null) {
    obj = {};
  }
  const color = obj.color;
  closure_1 = color;
  const borderless = obj.borderless;
  closure_2 = borderless;
  const radius = obj.radius;
  closure_3 = radius;
  const foreground = obj.foreground;
  closure_4 = foreground;
  const alpha = obj.alpha;
  closure_5 = alpha;
  const items = [, , , , , ];
  items[0] = alpha;
  items[1] = borderless;
  items[2] = color;
  items[3] = foreground;
  items[4] = radius;
  items[5] = arg1;
  return closure_2.useMemo(() => { /* body not rendered: F8424 */ }, items);
}
