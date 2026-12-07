module.exports = function f758(global, require, importDefault, importAll, module, exports, dependencyMap) {
  const obj = { enumerable: true, get() {

  return closure_1;

} };
  Object.defineProperty(exports, "isNativePlatformSupported", obj);
  exports.enableScreens = function enableScreens() {

  let flag = arg0;
  if (arg0 >= undefined) {
    flag = true;
  }
  closure_2 = flag;
  if (flag) {
    const UIManager = closure_0.UIManager;
    if (!UIManager.getViewManagerConfig("RNSScreen")) {
      const _console = console;
      console.error("Screen native module hasn't been linked. Please check the react-native-screens README for more details");
    }
  }

};
  exports.enableFreeze = function enableFreeze() {

  let flag = arg0;
  if (arg0 >= undefined) {
    flag = true;
  }
  closure_3 = flag;

};
  exports.screensEnabled = function screensEnabled() {

  return closure_2;

};
  exports.freezeEnabled = function freezeEnabled() {

  return closure_3;

};
  closure_0 = require(300);
  closure_1 = true;
  closure_2 = true;
  closure_3 = false;
}
