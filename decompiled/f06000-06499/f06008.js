function MissingIcon(arg0) {
  let color;
  let size;
  let style;
  ({ color, size, style } = arg0);
  const obj = { style: null, children: "\u23F7" };
  const items = [, , ];
  items[0] = closure_1_6.icon;
  items[1] = { color, fontSize: size };
  items[2] = style;
  obj.style = items;
  return closure_1_2().jsx(closure_1_4.Text, obj);
}
