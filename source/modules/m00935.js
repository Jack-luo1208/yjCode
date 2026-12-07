module.exports = function f937(global, require, importDefault, importAll, module, exports, dependencyMap) {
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
  closure_4 = function _reactnative() {

  const tmp = closure_0(closure_1[2]);
  closure_129_0 = tmp;
  closure_4 = function _reactnative() {

  return closure_0;

};
  return tmp;

};
  closure_6 = function ActivityContents() {
  var arg0;

  let children;
  let mode;
  ({ mode, children } = arg0);
  const jsx = closure_2().jsx;
  const obj = { mode, children: null };
  const Activity = closure_3().Activity;
  obj.children = closure_2().jsx(closure_5, { style: { display: "contents" }, children });
  return jsx(Activity, obj);

};
  const obj = { enumerable: true, get() {

  return closure_6;

} };
  Object.defineProperty(exports, "ActivityContents", obj);
  const NativeComponentRegistry = closure_4().NativeComponentRegistry;
  closure_5 = NativeComponentRegistry.get("ExpoRouterActivityContents", () => { /* body not rendered: F6428 */ });
}
