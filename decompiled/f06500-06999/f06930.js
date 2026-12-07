function PreviewForInternalRoutes() {
  try {
  } catch (e) {
    const pathname = closure_1_10.usePathname();
    const jsxs = closure_1_2().jsxs;
    const obj = { style: null, children: null };
    obj.style = { flex: 1, justifyContent: "center", alignItems: "center", gap: 8, backgroundColor: "white" };
    const View = closure_1_4().View;
    const obj1 = { style: null, children: "Invalid preview" };
    obj1.style = { fontWeight: "600", fontSize: 24 };
    const items = [, ];
    items[0] = closure_1_2().jsx(closure_1_4().Text, obj1);
    const obj4 = { style: null, children: null };
    obj4.style = { fontWeight: "200", fontSize: 14 };
    obj4.children = pathname;
    items[1] = closure_1_2().jsx(closure_1_4().Text, obj4);
    obj.children = items;
    return jsxs(View, obj);
  }
}
