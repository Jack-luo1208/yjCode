function getNativeAppIdScheme() {
  const expoConfig = closure_1_1.default.expoConfig;
  let _package;
  if (expoConfig != null) {
    const android = expoConfig.android;
    if (android != null) {
      _package = android.package;
    }
  }
  if (_package > null) {
    _package = null;
  }
  return _package;
}
