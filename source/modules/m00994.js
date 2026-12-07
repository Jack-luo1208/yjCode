module.exports = function f996(global, require, importDefault, importAll, module, exports, dependencyMap) {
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
  closure_12 = function validateStackPresentation() {
  var arg0;

  closure_0 = arg0;
  if (typeof arg0 === "function") {
    return () => { /* body not rendered: F9477 */ };
  } else {
    const presentation = arg0.presentation;
    if (presentation) {
      const arr = closure_11;
      if (!closure_11.includes(presentation)) {
        const _Error = Error;
        const mapped = arr.map(function() { /* body not rendered: F9478 */ });
        const _HermesInternal = HermesInternal;
        const self = this;
        const self2 = this;
        const error = new Error("Invalid presentation value \"" + presentation + "\" passed to Stack.Screen. Valid values are: " + mapped.join(", ") + ".");
        throw error;
      }
    }
    return arg0;
  }

};
  closure_13 = function appendScreenStackPropsToOptions() {
  var arg0, arg1;

  const obj = {};
  HermesBuiltin.arraySpread(obj, arg0);
  HermesBuiltin.arraySpread(obj, arg1.options);
  closure_0 = obj;
  closure_129_0 = obj;
  if (typeof obj !== "function") {
    const presentation = obj.presentation;
    if (presentation) {
      const arr = closure_11;
      if (!closure_11.includes(presentation)) {
        const _Error = Error;
        const mapped = arr.map(function() { /* body not rendered: F9478 */ });
        const _HermesInternal = HermesInternal;
        const self = this;
        const self2 = this;
        const error = new Error("Invalid presentation value \"" + presentation + "\" passed to Stack.Screen. Valid values are: " + mapped.join(", ") + ".");
        throw error;
      }
    }
  }
  const Children = closure_3().Children;
  const item = Children.forEach(arg1.children, () => { /* body not rendered: F9479 */ });
  return closure_0;

};
  const obj = {};
  Object.defineProperty(obj, "StackScreen", { get: function StackScreen() {

  return closure_10;

}, set: undefined });
  Object.defineProperty(obj, "appendScreenStackPropsToOptions", { get: function appendScreenStackPropsToOptions() {

  return closure_13;

}, set: undefined });
  Object.defineProperty(obj, "validateStackPresentation", { get: function validateStackPresentation() {

  return closure_12;

}, set: undefined });
  for (const key10023 in obj) {
    let tmp5 = key10023;
    let obj1 = { enumerable: true, get: null };
    let _Object2 = Object;
    let _Object = Object;
    obj1.get = Object.getOwnPropertyDescriptor(obj, key10023).get;
    let definePropertyResult1 = defineProperty(exports, key10023, obj1);
    continue;
  }
  closure_4 = require(883);
  closure_5 = require(942);
  closure_6 = require(953);
  const _module = require(991);
  closure_7 = _module;
  const _module1 = require(989);
  closure_8 = _module1;
  closure_9 = require(955);
  const obj4 = { Title: _module.StackTitle, BackButton: _module1.StackScreenBackButton };
  closure_10 = Object.assign(function StackScreen() {
  var arg0;

  const options = arg0.options;
  closure_0 = options;
  const children = arg0.children;
  const items = [];
  items[0] = options;
  const arraySpreadResult = HermesBuiltin.arraySpread({}, arg0, Object.assign({ children: 0, options: 0 }));
  const memo = closure_3().useMemo(() => { /* body not rendered: F9480 */ }, items);
  const jsxs = closure_2().jsxs;
  const obj = { children: null };
  const Fragment = closure_2().Fragment;
  const obj1 = {};
  const jsx = closure_2().jsx;
  const Screen = closure_5.Screen;
  HermesBuiltin.arraySpread(obj1, arraySpreadResult);
  obj1.options = memo;
  const items1 = [, ];
  items1[0] = jsx(Screen, obj1);
  items1[1] = children;
  obj.children = items1;
  return jsxs(Fragment, obj);

}, obj4);
  closure_11 = ["card", "modal", "transparentModal", "containedModal", "containedTransparentModal", "fullScreenModal", "formSheet", "pageSheet"];
}
