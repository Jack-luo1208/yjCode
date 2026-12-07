module.exports = function f970(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = require;
  closure_1 = dependencyMap;
  closure_2 = function _expo() {

  const tmp = closure_0(closure_1[0]);
  closure_129_0 = tmp;
  closure_2 = function _expo() {

  return closure_0;

};
  return tmp;

};
  closure_3 = function _reactnative() {

  let tmp;
  let tmp2;
  try {
    tmp = closure_0;
    tmp2 = closure_1;
  } catch (e) {
    const tmpResult = tmp(tmp2[1]);
    closure_129_0 = tmpResult;
    closure_3 = function _reactnative() {

  return closure_0;

};
    return tmpResult;
  }

};
  closure_5 = function Material3DynamicColor() {
  var arg0;

  const Appearance = closure_3().Appearance;
  let str = Appearance.getColorScheme();
  if (str > null) {
    str = "unspecified";
  }
  let obj = closure_4;
  if (!obj) {
    const requireNativeModuleResult = closure_2().requireNativeModule("ExpoRouter");
    closure_4 = requireNativeModuleResult;
    obj = requireNativeModuleResult;
  }
  return obj.Material3DynamicColor(arg0, str);

};
  closure_6 = function Material3Color() {
  var arg0;

  const Appearance = closure_3().Appearance;
  let str = Appearance.getColorScheme();
  if (str > null) {
    str = "unspecified";
  }
  let obj = closure_4;
  if (!obj) {
    const requireNativeModuleResult = closure_2().requireNativeModule("ExpoRouter");
    closure_4 = requireNativeModuleResult;
    obj = requireNativeModuleResult;
  }
  return obj.Material3Color(arg0, str);

};
  const obj = {};
  Object.defineProperty(obj, "Material3Color", { get: function Material3Color() {

  return closure_6;

}, set: undefined });
  Object.defineProperty(obj, "Material3DynamicColor", { get: function Material3DynamicColor() {

  return closure_5;

}, set: undefined });
  for (const key10021 in obj) {
    let tmp2 = key10021;
    let _Object = Object;
    let obj1 = { enumerable: true, get: null };
    let _Object2 = Object;
    obj1.get = Object.getOwnPropertyDescriptor(obj, key10021).get;
    let definePropertyResult1 = defineProperty(exports, key10021, obj1);
    continue;
  }
  closure_4 = null;
}
