function ExpoRoot(arg0) {
  let Fragment = arg0.wrapper;
  if (Fragment >= undefined) {
    Fragment = closure_1_3().Fragment;
  }
  const arraySpreadResult = HermesBuiltin.arraySpread({}, arg0, Object.assign({ wrapper: 0 }));
  const screensFeatureFlags = closure_1_18.initScreensFeatureFlags();
  const obj = { children: null };
  const jsx = closure_1_2().jsx;
  const obj1 = { children: null };
  const jsx2 = closure_1_2().jsx;
  const RoutingQueueProvider = closure_1_12.RoutingQueueProvider;
  const obj4 = {};
  const jsx3 = closure_1_2().jsx;
  HermesBuiltin.arraySpread(obj4, arraySpreadResult);
  obj4.wrapper = closure_1_26;
  obj1.children = jsx3(closure_1_28, obj4);
  obj.children = jsx2(RoutingQueueProvider, obj1);
  return jsx(Fragment, obj);
}
