function f606(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  let obj6;
  const obj = { enumerable: true, get() { /* body not rendered: F4824 */ } };
  Object.defineProperty(exports, "SafeAreaInsetsContext", obj);
  const obj1 = { enumerable: true, get() { /* body not rendered: F4825 */ } };
  Object.defineProperty(exports, "SafeAreaFrameContext", obj1);
  const obj8 = { enumerable: true, get() { /* body not rendered: F4826 */ } };
  Object.defineProperty(exports, "SafeAreaCornerAdaptedInsetsContext", obj8);
  exports.SafeAreaProvider = function SafeAreaProvider() { /* body not rendered: F4818 */ };
  exports.SafeAreaListener = function SafeAreaListener() { /* body not rendered: F4819 */ };
  exports.useSafeAreaInsets = function useSafeAreaInsets() { /* body not rendered: F4820 */ };
  exports.useSafeAreaFrame = function useSafeAreaFrame() { /* body not rendered: F4821 */ };
  exports.withSafeAreaInsets = function withSafeAreaInsets() { /* body not rendered: F4822 */ };
  exports.useSafeArea = function useSafeArea() { /* body not rendered: F4823 */ };
  const obj9 = { enumerable: true, get() { /* body not rendered: F4827 */ } };
  Object.defineProperty(exports, "SafeAreaConsumer", obj9);
  const obj10 = { enumerable: true, get() { /* body not rendered: F4828 */ } };
  Object.defineProperty(exports, "SafeAreaContext", obj10);
  const _module = require(dependencyMap[0]);
  closure_129_0 = _module;
  closure_129_1 = undefined;
  if (!_module) {
    const obj11 = {};
    closure_129_1 = obj11;
    if (_module) {
      const _Object = Object;
      const keys = Object.keys(_module);
      const item = keys.forEach(function() { /* body not rendered: F8617 */ });
    }
    obj11.default = _module;
    obj6 = obj11;
  } else {
    obj6 = _module;
  }
  closure_0 = obj6;
  const _module1 = require(dependencyMap[1]);
  closure_1 = _module1;
  closure_2 = require(dependencyMap[2]);
  closure_3 = require(dependencyMap[3]);
  const context = obj6.createContext(null);
  closure_4 = context;
  closure_5 = obj6.createContext(null);
  closure_6 = obj6.createContext(null);
  const StyleSheet = _module1.StyleSheet;
  closure_7 = StyleSheet.create({ fill: { flex: 1 } });
  closure_8 = "No safe area value available. Make sure you are rendering `<SafeAreaProvider>` at the top of your app.";
  closure_9 = context.Consumer;
  closure_10 = context;
}
