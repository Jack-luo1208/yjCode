function children(arg0) {
  let pressed = arg0.pressed;
  const hovered = arg0.hovered;
  const jsxs = closure_2_3().jsxs;
  const tmp = closure_2_27;
  const items = [, , , , ];
  ({ itemInnerContainer: arr[0], itemPressable: arr[1] } = closure_2_27);
  const obj1 = { paddingLeft: closure_2_12 + closure_1_4 * closure_2_12, backgroundColor: null };
  let str = "#151718";
  const View = closure_2_6().View;
  if (hovered) {
    str = "#202425";
  }
  obj1.backgroundColor = str;
  items[2] = obj1;
  if (pressed) {
    pressed = { backgroundColor: "#26292b" };
  }
  const obj8 = { testID: "sitemap-item", style: items, children: null };
  items[3] = pressed;
  items[4] = closure_1_0;
  const jsxs2 = closure_2_3().jsxs;
  const obj9 = { style: { flexDirection: "row", alignItems: "center" }, children: null };
  const items1 = [, ];
  items1[0] = closure_1_1;
  const View2 = closure_2_6().View;
  const obj10 = { style: tmp.filename, children: closure_1_3 };
  items1[1] = closure_2_3().jsx(closure_2_6().Text, obj10);
  obj9.children = items1;
  const items2 = [, ];
  items2[0] = jsxs2(View2, obj9);
  const jsxs3 = closure_2_3().jsxs;
  const obj11 = { style: { flexDirection: "row", alignItems: "center" }, children: null };
  let jsxResult = closure_1_5;
  const View3 = closure_2_6().View;
  if (jsxResult) {
    const obj12 = { style: null, children: null };
    const items3 = [, ];
    items3[0] = tmp.virtual;
    items3[1] = { marginRight: 8 };
    obj12.style = items3;
    obj12.children = tmp2;
    jsxResult = closure_2_3().jsx(closure_2_6().Text, obj12);
  }
  const items4 = [, ];
  items4[0] = jsxResult;
  items4[1] = closure_1_2;
  obj11.children = items4;
  items2[1] = jsxs3(View3, obj11);
  obj8.children = items2;
  return jsxs(View, obj8);
}
