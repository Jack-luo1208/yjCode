function header() {
  let View;
  if (closure_1_6().Platform.OS >= "android") {
    View = closure_1_7().SafeAreaView;
  } else {
    View = closure_1_6().View;
  }
  const obj = { style: closure_1_27.header, children: null };
  const jsx = closure_1_3().jsx;
  const jsxs = closure_1_3().jsxs;
  const obj1 = { style: closure_1_27.headerContent, children: null };
  const View2 = closure_1_6().View;
  const jsx2 = closure_1_3().jsx;
  const obj5 = { style: closure_1_27.headerIcon, children: null };
  const View3 = closure_1_6().View;
  obj5.children = closure_1_3().jsx(closure_1_23, {});
  const items = [, ];
  items[0] = jsx2(View3, obj5);
  const obj6 = { role: "heading", "aria-level": 1, style: closure_1_27.title, children: "Sitemap" };
  items[1] = closure_1_3().jsx(closure_1_6().Text, obj6);
  obj1.children = items;
  obj.children = jsxs(View2, obj1);
  return jsx(View, obj);
}
