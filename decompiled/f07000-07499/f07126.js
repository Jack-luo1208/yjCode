function StandardErrorView(arg0) {
  const error = arg0.error;
  const jsxs = closure_1_2().jsxs;
  const obj = { style: { marginBottom: 12, gap: 4, flexWrap: "nowrap" }, children: null };
  const View = closure_1_4().View;
  const items = [, ];
  const obj1 = { role: "heading", "aria-level": 1, style: closure_1_14.title, children: "Something went wrong" };
  items[0] = closure_1_2().jsx(closure_1_4().Text, obj1);
  const obj4 = { testID: "router_error_message", role: "heading", "aria-level": 2, style: closure_1_14.errorMessage, children: null };
  const items1 = ["Error: "];
  items1[1] = error.message;
  obj4.children = items1;
  items[1] = closure_1_2().jsxs(closure_1_4().Text, obj4);
  obj.children = items;
  return jsxs(View, obj);
}
