function FormText(arg0) {
  let children;
  let right;
  ({ children, right } = arg0);
  const jsxs = closure_1_3().jsxs;
  const obj = { style: closure_1_27.systemInfoItem, children: null };
  const View = closure_1_6().View;
  const items = [, , ];
  const obj1 = { style: closure_1_27.systemInfoLabel, numberOfLines: 1, ellipsizeMode: "tail", children };
  items[0] = closure_1_3().jsx(closure_1_6().Text, obj1);
  items[1] = closure_1_3().jsx(closure_1_6().View, { style: { flex: 1 } });
  const obj4 = { selectable: true, style: null, numberOfLines: 1, ellipsizeMode: "tail", children: right };
  const items1 = [, ];
  ({ systemInfoValue: arr2[0], code: arr2[1] } = closure_1_27);
  obj4.style = items1;
  items[2] = closure_1_3().jsx(closure_1_6().Text, obj4);
  obj.children = items;
  return jsxs(View, obj);
}
