module.exports = function f767(global, require, importDefault, importAll, module, exports, dependencyMap) {
  const obj = { enumerable: true, get() {

  return closure_1;

} };
  Object.defineProperty(exports, "isSearchBarAvailableForCurrentPlatform", obj);
  const obj1 = { enumerable: true, get() {

  return closure_2;

} };
  Object.defineProperty(exports, "isHeaderBarButtonsAvailableForCurrentPlatform", obj1);
  exports.executeNativeBackPress = function executeNativeBackPress() {

  const BackHandler = closure_0.BackHandler;
  BackHandler.exitApp();
  return true;

};
  exports.parseBooleanToOptionalBooleanNativeProp = function parseBooleanToOptionalBooleanNativeProp() { /* body not rendered: F5692 */ };
  closure_0 = require(300);
  const items = ["ios", "android"];
  closure_1 = items.includes("android");
  closure_2 = false;
}
