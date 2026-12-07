function children(arg0) {
  let hovered;
  let pressed;
  ({ hovered, pressed } = arg0);
  const jsx = closure_1_2().jsx;
  const items = [, , , ];
  items[0] = closure_1_15.link;
  const Text = closure_1_5().Text;
  const Platform = closure_1_5().Platform;
  items[1] = Platform.select({ web: { transitionDuration: "200ms", opacity: 1 } });
  if (hovered) {
    hovered = { opacity: 0.8, textDecorationLine: "underline" };
  }
  items[2] = hovered;
  if (pressed) {
    pressed = { opacity: 0.8 };
  }
  items[3] = pressed;
  return jsx(Text, { style: items, children: "Sitemap" });
}
