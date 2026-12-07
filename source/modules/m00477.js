module.exports = function f479(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp4;
  const obj = { enumerable: true, get() {

  return closure_3;

} };
  Object.defineProperty(exports, "default", obj);
  const _module = require(478);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  closure_0 = tmp4;
  closure_1 = require(62).default;
  closure_2 = require(22);
  closure_3 = { showActionSheetWithOptions() {
  var arg0, arg1;

  let cancelButtonTintColor;
  let disabledButtonTintColor;
  let tintColor;
  const tmp2 = closure_2;
  let tmp3 = typeof arg0 === "object";
  if (typeof arg0 === "object") {
    tmp3 = arg0 !== null;
  }
  tmp2(tmp3, "Options must be a valid object");
  tmp2(typeof arg1 === "function", "Must provide a valid callback");
  tmp2(closure_0.default, "ActionSheetManager doesn't exist");
  const destructiveButtonIndex = arg0.destructiveButtonIndex;
  ({ tintColor, cancelButtonTintColor, disabledButtonTintColor } = arg0);
  let tmp9 = destructiveButtonIndex;
  const arraySpreadResult = HermesBuiltin.arraySpread({}, arg0, Object.assign({ tintColor: 0, cancelButtonTintColor: 0, disabledButtonTintColor: 0, destructiveButtonIndex: 0 }));
  const tmp6 = closure_0;
  if (!Array.isArray(destructiveButtonIndex)) {
    tmp9 = null;
    if (typeof destructiveButtonIndex === "number") {
      const items = [];
      items[0] = destructiveButtonIndex;
      tmp9 = items;
    }
  }
  const tmp10 = closure_1(tintColor);
  const tmp11 = closure_1(cancelButtonTintColor);
  const tmp12 = closure_1(disabledButtonTintColor);
  const tmp13 = tmp10 == null || typeof tmp10 === "number";
  tmp2(tmp13, "Unexpected color given for ActionSheetIOS.showActionSheetWithOptions tintColor");
  const tmp15 = tmp11 == null || typeof tmp11 === "number";
  tmp2(tmp15, "Unexpected color given for ActionSheetIOS.showActionSheetWithOptions cancelButtonTintColor");
  const tmp17 = tmp12 == null || typeof tmp12 === "number";
  tmp2(tmp17, "Unexpected color given for ActionSheetIOS.showActionSheetWithOptions disabledButtonTintColor");
  const obj = {};
  const showActionSheetWithOptions = tmp6.default.showActionSheetWithOptions;
  const _default = tmp6.default;
  HermesBuiltin.arraySpread(obj, arraySpreadResult);
  obj.tintColor = tmp10;
  obj.cancelButtonTintColor = tmp11;
  obj.disabledButtonTintColor = tmp12;
  obj.destructiveButtonIndices = tmp9;
  const result = showActionSheetWithOptions(obj, arg1);

}, showShareActionSheetWithOptions() {
  var arg0, arg1, arg2;

  const tmp2 = closure_2;
  let tmp3 = typeof arg0 === "object";
  if (typeof arg0 === "object") {
    tmp3 = arg0 !== null;
  }
  tmp2(tmp3, "Options must be a valid object");
  tmp2(typeof arg1 === "function", "Must provide a valid failureCallback");
  tmp2(typeof arg2 === "function", "Must provide a valid successCallback");
  tmp2(closure_0.default, "ActionSheetManager doesn't exist");
  const obj = {};
  const showShareActionSheetWithOptions = closure_0.default.showShareActionSheetWithOptions;
  const _default = closure_0.default;
  HermesBuiltin.arraySpread(obj, arg0);
  obj.tintColor = closure_1(arg0.tintColor);
  const result = showShareActionSheetWithOptions(obj, arg1, arg2);

}, dismissActionSheet() {

  closure_2(closure_0.default, "ActionSheetManager doesn't exist");
  const tmp = closure_0;
  if (typeof closure_0.default.dismissActionSheet === "function") {
    const _default = tmp.default;
    _default.dismissActionSheet();
  }

} };
}
