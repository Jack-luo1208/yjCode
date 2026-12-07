function children(arg0) {
  let hovered;
  let pressed;
  ({ hovered, pressed } = arg0);
  const jsx = closure_2_2().jsx;
  const obj = { onPress() { /* body not rendered: F10865 */ }, style: null, children: "Go back" };
  const items = [, , , ];
  items[0] = closure_2_15.link;
  const Text = closure_2_5().Text;
  const Platform = closure_2_5().Platform;
  items[1] = Platform.select({ web: { transitionDuration: "200ms", opacity: 1 } });
  if (hovered) {
    hovered = { opacity: 0.8, textDecorationLine: "underline" };
  }
  items[2] = hovered;
  if (pressed) {
    pressed = { opacity: 0.8 };
  }
  items[3] = pressed;
  obj.style = items;
  return jsx(Text, obj);
}
