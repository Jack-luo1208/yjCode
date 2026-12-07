function f608(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  const obj = { enumerable: true, get() { /* body not rendered: F4830 */ } };
  Object.defineProperty(exports, "default", obj);
  const obj1 = { enumerable: true, get() { /* body not rendered: F4831 */ } };
  Object.defineProperty(exports, "__INTERNAL_VIEW_CONFIG", obj1);
  const _module = require(dependencyMap[0]);
  const _module1 = require(dependencyMap[1]);
  const obj6 = { uiViewClassName: "RNCSafeAreaProvider", directEventTypes: { topInsetsChange: { registrationName: "onInsetsChange" } }, validAttributes: null };
  const obj7 = {};
  HermesBuiltin.arraySpread(obj7, require(dependencyMap[2]).ConditionallyIgnoredEventHandlers({ onInsetsChange: true }));
  obj6.validAttributes = obj7;
  closure_0 = obj6;
  closure_1 = _module1.get("RNCSafeAreaProvider", function() { /* body not rendered: F4832 */ });
}
