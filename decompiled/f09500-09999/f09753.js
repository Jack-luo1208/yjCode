function children(arg0) {
  let hovered;
  let pressed;
  let str;
  ({ hovered, pressed } = arg0);
  const jsx = closure_1_2().jsx;
  const items = [, ];
  items[0] = closure_1_14.buttonInner;
  let obj = hovered;
  const View = closure_1_4().View;
  const tmp = closure_1_14;
  if (!hovered) {
    obj = pressed;
  }
  if (obj) {
    obj = { backgroundColor: "white" };
  }
  const obj1 = { style: items, children: null };
  items[1] = obj;
  const jsx2 = closure_1_2().jsx;
  const items1 = [, ];
  items1[0] = tmp.buttonText;
  const Text = closure_1_4().Text;
  if (hovered) {
    str = "black";
  } else {
    str = "white";
  }
  items1[1] = { color: str };
  obj1.children = jsx2(Text, { style: items1, children: "Retry" });
  return jsx(View, obj1);
}
