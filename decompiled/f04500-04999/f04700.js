function AppEntryNotFound() {
  const obj = { style: closure_1_2.container, children: null };
  const jsxs = closure_1_0.jsxs;
  const View = closure_1_1.View;
  const items = [, ];
  const obj1 = { style: closure_1_2.errorTitle, children: "App entry not found" };
  items[0] = closure_1_0.jsx(closure_1_1.Text, obj1);
  const obj4 = { style: closure_1_2.errorDescription, children: "The app entry point named \"main\" was not registered. This may be due to an uncaught error thrown from a module's top-level code. Refer to the CLI logs and the native device logs for more detail." };
  items[1] = closure_1_0.jsx(closure_1_1.Text, obj4);
  obj.children = items;
  return jsxs(View, obj);
}
