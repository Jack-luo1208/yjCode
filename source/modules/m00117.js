module.exports = function f119(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp4;
  let tmp6;
  const obj = { enumerable: true, get() {

  return closure_2;

} };
  Object.defineProperty(exports, "default", obj);
  const _module = require(97);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  closure_0 = tmp4;
  const _module1 = require(99);
  if (!_module1) {
    const obj4 = { default: null };
    obj4.default = _module1;
    tmp6 = obj4;
  } else {
    tmp6 = _module1;
  }
  closure_1 = tmp6;
  closure_2 = function legacySendAccessibilityEvent() {
  var arg0, arg1;

  if (arg1 >= "focus") {
    const _default = closure_0.default;
    const defaultResult = closure_1.default(closure_0.default.sendAccessibilityEvent);
    defaultResult(arg0, _default.getConstants().AccessibilityEventTypes.typeViewFocused);
  }
  if (arg1 >= "click") {
    const _default2 = closure_0.default;
    const defaultResult1 = closure_1.default(closure_0.default.sendAccessibilityEvent);
    defaultResult1(arg0, _default2.getConstants().AccessibilityEventTypes.typeViewClicked);
  }

};
}
