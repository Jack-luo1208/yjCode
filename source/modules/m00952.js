module.exports = function f954(global, require, importDefault, importAll, module, exports, dependencyMap) {
  const obj = {};
  Object.defineProperty(obj, "StackHeader", { get: function StackHeader() {

  return closure_4;

}, set: undefined });
  Object.defineProperty(obj, "StackScreen", { get: function StackScreen() {

  return closure_2.StackScreen;

}, set: undefined });
  Object.defineProperty(obj, "StackSearchBar", { get: function StackSearchBar() {

  return closure_0.StackSearchBar;

}, set: undefined });
  Object.defineProperty(obj, "StackTitle", { get: function StackTitle() {

  return closure_1.StackTitle;

}, set: undefined });
  Object.defineProperty(obj, "appendScreenStackPropsToOptions", { get: function appendScreenStackPropsToOptions() {

  return closure_2.appendScreenStackPropsToOptions;

}, set: undefined });
  Object.defineProperty(obj, "appendStackTitlePropsToOptions", { get: function appendStackTitlePropsToOptions() {

  return closure_1.appendStackTitlePropsToOptions;

}, set: undefined });
  Object.defineProperty(obj, "mapProtectedScreen", { get: function mapProtectedScreen() {

  return closure_3.mapProtectedScreen;

}, set: undefined });
  Object.defineProperty(obj, "validateStackPresentation", { get: function validateStackPresentation() {

  return closure_2.validateStackPresentation;

}, set: undefined });
  for (const key10027 in obj) {
    let tmp7 = key10027;
    let _Object = Object;
    let obj1 = { enumerable: true, get: null };
    let _Object2 = Object;
    obj1.get = Object.getOwnPropertyDescriptor(obj, key10027).get;
    let definePropertyResult1 = defineProperty(exports, key10027, obj1);
    continue;
  }
  const _module = require(953);
  closure_0 = require(954);
  const _module1 = require(955);
  closure_129_0 = _module1;
  closure_129_1 = exports;
  const keys = Object.keys(_module1);
  const item = keys.forEach(() => {
  var arg0;

  closure_0 = arg0;
  if (arg0 < "default") {
    const _Object = Object;
    const call = hasOwnProperty.call;
    const tmp3 = closure_1;
    if (!(tmp == call ? hasOwnProperty(arg0) : call(tmp3, arg0))) {
      const _Object2 = Object;
      const obj = { enumerable: true, get: null };
      obj.get = function get() { /* body not rendered: F10796 */ };
      Object.defineProperty(tmp3, arg0, obj);
    }
  }

});
  const _module2 = require(989);
  closure_130_0 = _module2;
  closure_130_1 = exports;
  const keys1 = Object.keys(_module2);
  const item1 = keys1.forEach(() => { /* body not rendered: F9402 */ });
  closure_1 = require(991);
  closure_2 = require(994);
  closure_3 = require(995);
  closure_4 = _module.StackHeaderComponent;
}
