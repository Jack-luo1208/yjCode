function isSupportedInterpolationParam(arg0) {
  let hasOwnProperty;
  try {
    hasOwnProperty = closure_1_3.hasOwnProperty;
  } catch (e) {
    return hasOwnProperty(arg0);
  }
}
