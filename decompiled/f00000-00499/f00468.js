function f468(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  let defineProperty;
  try {
    defineProperty = Object.defineProperty;
  } catch (e) {
    defineProperty(exports, "__esModule", { value: true });
    const _Object = Object;
    const obj = { enumerable: true, get: null };
    obj.get = function get() { /* body not rendered: F4320 */ };
    Object.defineProperty(exports, "default", obj);
    const _Object2 = Object;
    const obj1 = { enumerable: true, get: null };
    obj1.get = function get() { /* body not rendered: F4321 */ };
    Object.defineProperty(exports, "__INTERNAL_VIEW_CONFIG", obj1);
    const _module = require(dependencyMap[0]);
    const _module1 = require(dependencyMap[1]);
    const obj7 = { uiViewClassName: "VirtualView", directEventTypes: null, validAttributes: null };
    const obj8 = { topModeChange: null };
    obj8.topModeChange = { registrationName: "onModeChange" };
    obj7.directEventTypes = obj8;
    const obj9 = { initialHidden: true, removeClippedSubviews: true, renderState: true };
    HermesBuiltin.arraySpread(obj9, require(dependencyMap[2]).ConditionallyIgnoredEventHandlers({ onModeChange: true }));
    obj7.validAttributes = obj9;
    closure_0 = obj7;
    closure_1 = _module1.get("VirtualView", function() { /* body not rendered: F4322 */ });
  }
}
