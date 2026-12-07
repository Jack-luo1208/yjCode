function check(arg0) {
  let _default;
  let tmp2;
  try {
    tmp2 = closure_1_1;
    _default = closure_1_2.default;
  } catch (e) {
    _default(tmp2.default, "PermissionsAndroid is not installed correctly.");
    const _default2 = tmp2.default;
    return _default2.checkPermission(arg0);
  }
}
