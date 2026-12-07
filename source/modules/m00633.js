module.exports = function f635(global, require, importDefault, importAll, module, exports, dependencyMap) {
  const obj = {};
  Object.defineProperty(obj, "DarkTheme", { get: function DarkTheme() {

  return closure_3.DarkTheme;

}, set: undefined });
  Object.defineProperty(obj, "DefaultTheme", { get: function DefaultTheme() {

  return closure_4.DefaultTheme;

}, set: undefined });
  Object.defineProperty(obj, "LinkingContext", { get: function LinkingContext() {

  return closure_0.LinkingContext;

}, set: undefined });
  Object.defineProperty(obj, "LocaleDirContext", { get: function LocaleDirContext() {

  return closure_1.LocaleDirContext;

}, set: undefined });
  Object.defineProperty(obj, "ServerContainer", { get: function ServerContainer() {

  return closure_2.ServerContainer;

}, set: undefined });
  Object.defineProperty(obj, "useLinkBuilder", { get: function useLinkBuilder() {

  return closure_5.useLinkBuilder;

}, set: undefined });
  Object.defineProperty(obj, "useLinkTo", { get: function useLinkTo() {

  return closure_6.useLinkTo;

}, set: undefined });
  Object.defineProperty(obj, "useLocale", { get: function useLocale() {

  return closure_7.useLocale;

}, set: undefined });
  Object.defineProperty(obj, "useRoutePath", { get: function useRoutePath() {

  return closure_8.useRoutePath;

}, set: undefined });
  Object.defineProperty(obj, "useScrollToTop", { get: function useScrollToTop() {

  return closure_9.useScrollToTop;

}, set: undefined });
  for (const key10031 in obj) {
    let tmp6 = key10031;
    let _Object = Object;
    let obj1 = { enumerable: true, get: null };
    let _Object2 = Object;
    obj1.get = Object.getOwnPropertyDescriptor(obj, key10031).get;
    let definePropertyResult1 = defineProperty(exports, key10031, obj1);
    continue;
  }
  closure_0 = require(634);
  closure_1 = require(635);
  closure_2 = require(636);
  closure_3 = require(743);
  closure_4 = require(745);
  const _module = require(746);
  closure_129_0 = _module;
  closure_129_1 = exports;
  const keys = Object.keys(_module);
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
      obj.get = function get() { /* body not rendered: F10515 */ };
      Object.defineProperty(tmp3, arg0, obj);
    }
  }

});
  closure_5 = require(747);
  closure_6 = require(748);
  closure_7 = require(749);
  closure_8 = require(750);
  closure_9 = require(751);
  const _module1 = require(637);
  closure_130_0 = _module1;
  closure_130_1 = exports;
  const keys1 = Object.keys(_module1);
  const item1 = keys1.forEach(() => { /* body not rendered: F8682 */ });
}
