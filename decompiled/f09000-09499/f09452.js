function f9452(arg0, arg1) {
  const jsxs = closure_2_2().jsxs;
  let jsxResult = arg1 > 0;
  const Fragment = closure_2_3().Fragment;
  if (jsxResult) {
    const obj = { modifiers: null };
    const jsx = closure_2_2().jsx;
    const items = [];
    items[0] = closure_1_3(closure_2_17);
    obj.modifiers = items;
    jsxResult = jsx(closure_1_2, obj);
  }
  const obj1 = { children: null };
  const items1 = [, ];
  items1[0] = jsxResult;
  const obj6 = { shapes: null, containerColor: closure_1_0, children: null };
  const obj7 = { index: arg1, count: closure_1_4.length };
  obj6.shapes = obj7;
  const jsx2 = closure_2_2().jsx;
  const obj8 = { entries: arg0.entries };
  obj6.children = closure_2_2().jsx(closure_2_23, obj8);
  items1[1] = jsx2(closure_1_1, obj6);
  obj1.children = items1;
  return jsxs(Fragment, obj1, arg0.key);
}
