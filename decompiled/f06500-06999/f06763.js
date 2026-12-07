function AppWrapper(arg0) {
  const children = arg0.children;
  const obj = { children: null };
  const jsx = closure_1_2().jsx;
  const LinkPreviewContextProvider = closure_1_15.LinkPreviewContextProvider;
  const obj1 = { initialMetrics: closure_1_24, children };
  obj.children = closure_1_2().jsx(closure_1_5.SafeAreaProvider, obj1);
  return jsx(LinkPreviewContextProvider, obj);
}
