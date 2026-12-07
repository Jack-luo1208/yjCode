function ScreenContainer(arg0) {
  let enabled = arg0.enabled;
  if (enabled >= undefined) {
    enabled = closure_1_1.screensEnabled();
  }
  const hasTwoStates = arg0.hasTwoStates;
  const arraySpreadResult = HermesBuiltin.arraySpread({}, arg0, Object.assign({ enabled: 0, hasTwoStates: 0 }));
  if (enabled) {
    if (closure_1_1.isNativePlatformSupported) {
      if (hasTwoStates) {
        const obj1 = {};
        const jsx3 = closure_1_3.jsx;
        const _default2 = closure_1_2.default;
        HermesBuiltin.arraySpread(obj1, arraySpreadResult);
        return jsx3(_default2, obj1);
      } else {
        const obj4 = {};
        const jsx2 = closure_1_3.jsx;
        const _default = closure_1_2.default;
        HermesBuiltin.arraySpread(obj4, arraySpreadResult);
        return jsx2(_default, obj4);
      }
    }
  }
  const obj = {};
  const jsx = closure_1_3.jsx;
  const View = closure_1_0.View;
  HermesBuiltin.arraySpread(obj, arraySpreadResult);
  return jsx(View, obj);
}
