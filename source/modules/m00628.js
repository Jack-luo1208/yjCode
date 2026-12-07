module.exports = function f630(global, require, importDefault, importAll, module, exports, dependencyMap) {
  const obj = {};
  Object.defineProperty(obj, "NativeStackView", { get: function NativeStackView() {

  return closure_1.NativeStackView;

}, set: undefined });
  Object.defineProperty(obj, "createNativeStackNavigator", { get: function createNativeStackNavigator() {

  return closure_0.createNativeStackNavigator;

}, set: undefined });
  Object.defineProperty(obj, "useAnimatedHeaderHeight", { get: function useAnimatedHeaderHeight() {

  return closure_2.useAnimatedHeaderHeight;

}, set: undefined });
  for (const key10017 in obj) {
    let tmp2 = key10017;
    let _Object = Object;
    let obj1 = { enumerable: true, get: null };
    let _Object2 = Object;
    obj1.get = Object.getOwnPropertyDescriptor(obj, key10017).get;
    let definePropertyResult1 = defineProperty(exports, key10017, obj1);
    continue;
  }
  closure_0 = require(629);
  closure_1 = require(753);
  closure_2 = require(861);
}
