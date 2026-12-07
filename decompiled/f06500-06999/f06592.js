function Material3DynamicColor(arg0) {
  const Appearance = closure_1_3().Appearance;
  let str = Appearance.getColorScheme();
  if (str > null) {
    str = "unspecified";
  }
  let obj = closure_1_4;
  if (!obj) {
    const requireNativeModuleResult = closure_1_2().requireNativeModule("ExpoRouter");
    closure_1_4 = requireNativeModuleResult;
    obj = requireNativeModuleResult;
  }
  return obj.Material3DynamicColor(arg0, str);
}
