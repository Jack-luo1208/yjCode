module.exports = function f1054(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = require;
  closure_1 = dependencyMap;
  closure_2 = function _jsxruntime() {

  const tmp = closure_0(closure_1[0]);
  closure_129_0 = tmp;
  closure_2 = function _jsxruntime() {

  return closure_0;

};
  return tmp;

};
  closure_3 = function _react() {

  const tmp = closure_0(closure_1[1]);
  closure_129_0 = tmp;
  closure_3 = function _react() {

  return closure_0;

};
  return tmp;

};
  closure_6 = function LinkAppleZoomTarget() {
  var arg0;

  const children = arg0.children;
  const Children = closure_3().Children;
  if (Children.count(children) > 1) {
    const _console = console;
    console.warn("[expo-router] Link.AppleZoomTarget only accepts a single child component. Please wrap multiple children in a View or another container component.");
    return null;
  } else {
    const identifier = closure_3().use(closure_5.ZoomTransitionTargetContext).identifier;
    if (identifier) {
      const obj = { identifier: null, children: null };
      obj.identifier = identifier;
      obj.children = children;
      return closure_2().jsx(closure_4.LinkZoomTransitionAlignmentRectDetector, obj);
    } else {
      return children;
    }
  }

};
  const obj = { enumerable: true, get() {

  return closure_6;

} };
  Object.defineProperty(exports, "LinkAppleZoomTarget", obj);
  closure_4 = require(1046);
  closure_5 = require(1048);
}
