function ExpoLink(arg0) {
  const obj = { linkProps: arg0, children: null };
  const jsx = closure_1_2().jsx;
  const ZoomTransitionSourceContextProvider = closure_1_8.ZoomTransitionSourceContextProvider;
  const obj1 = {};
  const jsx2 = closure_1_2().jsx;
  HermesBuiltin.arraySpread(obj1, arg0);
  obj.children = jsx2(closure_1_11, obj1);
  return jsx(ZoomTransitionSourceContextProvider, obj);
}
