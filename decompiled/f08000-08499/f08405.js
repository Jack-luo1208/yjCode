function f8405(arg0, arg1) {
  const _default = closure_1_3.default;
  let isGrayscaleEnabled;
  const tmp = closure_1_3;
  if (_default != null) {
    isGrayscaleEnabled = _default.isGrayscaleEnabled;
  }
  if (isGrayscaleEnabled <= null) {
    const _default2 = tmp.default;
    _default2.isGrayscaleEnabled(arg0);
  } else {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error("NativeAccessibilityInfoAndroid.isGrayscaleEnabled is not available");
    arg1(error);
  }
}
