function showShareActionSheetWithOptions(arg0, arg1, arg2) {
  const tmp2 = closure_1_2;
  let tmp3 = typeof arg0 === "object";
  if (typeof arg0 === "object") {
    tmp3 = arg0 !== null;
  }
  tmp2(tmp3, "Options must be a valid object");
  tmp2(typeof arg1 === "function", "Must provide a valid failureCallback");
  tmp2(typeof arg2 === "function", "Must provide a valid successCallback");
  tmp2(closure_1_0.default, "ActionSheetManager doesn't exist");
  const obj = {};
  const showShareActionSheetWithOptions = closure_1_0.default.showShareActionSheetWithOptions;
  const _default = closure_1_0.default;
  HermesBuiltin.arraySpread(obj, arg0);
  obj.tintColor = closure_1_1(arg0.tintColor);
  const result = showShareActionSheetWithOptions(obj, arg1, arg2);
}
