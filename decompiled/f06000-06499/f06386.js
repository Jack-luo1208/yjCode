function MaybeScreenContainer(arg0) {
  const enabled = arg0.enabled;
  const arraySpreadResult = HermesBuiltin.arraySpread({}, arg0, Object.assign({ enabled: 0 }));
  const tmp3 = closure_1_4;
  let screensEnabledResult;
  if (closure_1_4 != null) {
    const screensEnabled = tmp3.screensEnabled;
    if (screensEnabled != null) {
      screensEnabledResult = screensEnabled();
    }
  }
  const jsx = closure_1_2().jsx;
  if (screensEnabledResult) {
    const obj1 = { enabled: null };
    obj1.enabled = enabled;
    const ScreenContainer = tmp3.ScreenContainer;
    HermesBuiltin.arraySpread(obj1, arraySpreadResult);
    return jsx(ScreenContainer, obj1);
  } else {
    const obj = {};
    const View = closure_1_3().View;
    HermesBuiltin.arraySpread(obj, arraySpreadResult);
    return jsx(View, obj);
  }
}
