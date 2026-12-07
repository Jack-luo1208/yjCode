function MaybeScreen(arg0) {
  let active;
  let enabled;
  ({ enabled, active } = arg0);
  const arraySpreadResult = HermesBuiltin.arraySpread({}, arg0, Object.assign({ enabled: 0, active: 0 }));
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
    const obj1 = {};
    const Screen = tmp3.Screen;
    HermesBuiltin.arraySpread(obj1, arraySpreadResult);
    obj1.enabled = enabled;
    obj1.activityState = active;
    obj1.freezeOnBlur = false;
    return jsx(Screen, obj1);
  } else {
    const obj = {};
    const View = closure_1_3().View;
    HermesBuiltin.arraySpread(obj, arraySpreadResult);
    return jsx(View, obj);
  }
}
