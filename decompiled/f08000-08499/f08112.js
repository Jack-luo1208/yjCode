function _isUsingNativeDriver() {
  const _default = closure_2_0.default;
  let flag = _default.isNativeDriverForced();
  if (!flag) {
    flag = closure_1_1.useNativeDriver;
  }
  if (!flag) {
    flag = false;
  }
  return flag;
}
