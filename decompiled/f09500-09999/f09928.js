function style(arg0) {
  const obj = { minHeight: closure_2_2.MIN_TOUCH, paddingHorizontal: null, paddingVertical: null, borderRadius: null, backgroundColor: closure_1_2.bg, borderWidth: 1, borderColor: closure_1_2.border, alignItems: "center", justifyContent: "center", flexDirection: "row", gap: null, opacity: null };
  const tmp2 = closure_2_2;
  const space = closure_2_2.space;
  obj.paddingHorizontal = closure_1_1 ? space.md : space.xl;
  const space2 = tmp2.space;
  obj.paddingVertical = closure_1_1 ? space2.sm : space2.md;
  obj.borderRadius = tmp2.radius.control;
  obj.gap = tmp2.space.sm;
  let num = 0.5;
  if (!closure_1_3) {
    let num2 = 1;
    if (tmp) {
      num2 = 0.85;
    }
    num = num2;
  }
  obj.opacity = num;
  const items = [, ];
  items[0] = obj;
  items[1] = closure_1_0;
  return items;
}
