function checkPermission(arg0) {
  console.warn("\"PermissionsAndroid.checkPermission\" is deprecated. Use \"PermissionsAndroid.check\" instead");
  closure_1_2.default(closure_1_1.default, "PermissionsAndroid is not installed correctly.");
  const _default = closure_1_1.default;
  return _default.checkPermission(arg0);
}
