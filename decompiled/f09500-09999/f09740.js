function children(arg0) {
  let hovered;
  let pressed;
  ({ hovered, pressed } = arg0);
  const jsx = closure_2_2().jsx;
  const items = [, , , , ];
  ({ pageLink: arr[0], secondaryText: arr[1] } = closure_2_15);
  const Text = closure_2_5().Text;
  const Platform = closure_2_5().Platform;
  items[2] = Platform.select({ web: { transitionDuration: "200ms", opacity: 1 } });
  if (hovered) {
    hovered = { opacity: 0.8, textDecorationLine: "underline" };
  }
  items[3] = hovered;
  if (pressed) {
    pressed = { opacity: 0.8 };
  }
  const obj = { style: items, children: closure_1_3 };
  items[4] = pressed;
  return jsx(Text, obj);
}
