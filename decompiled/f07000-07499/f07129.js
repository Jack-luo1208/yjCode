function InfoRow(arg0) {
  const right = arg0.right;
  const obj = { fontSize: 16, color: "white" };
  const title = arg0.title;
  const jsxs = closure_1_2().jsxs;
  const obj1 = { style: { flexDirection: "row", justifyContent: "space-between" }, children: null };
  const View = closure_1_4().View;
  const items = [, ];
  items[0] = closure_1_2().jsx(closure_1_4().Text, { selectable: true, allowFontScaling: true, style: obj, children: title });
  let jsxResult = right;
  if (jsxResult) {
    const obj4 = { selectable: true, allowFontScaling: true, style: null, children: null };
    const items1 = [, ];
    items1[0] = obj;
    items1[1] = closure_1_14.code;
    obj4.style = items1;
    obj4.children = right;
    jsxResult = closure_1_2().jsx(closure_1_4().Text, obj4);
  }
  items[1] = jsxResult;
  obj1.children = items;
  return jsxs(View, obj1);
}
