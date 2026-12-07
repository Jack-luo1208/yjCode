module.exports = function f1032(global, require, importDefault, importAll, module, exports, dependencyMap) {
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
  const obj = {};
  Object.defineProperty(obj, "Link", { get: function Link() {

  return closure_5;

}, set: undefined });
  Object.defineProperty(obj, "Redirect", { get: function Redirect() {

  return closure_4.Redirect;

}, set: undefined });
  for (const key10018 in obj) {
    let tmp6 = key10018;
    let _Object = Object;
    let obj1 = { enumerable: true, get: null };
    let _Object2 = Object;
    obj1.get = Object.getOwnPropertyDescriptor(obj, key10018).get;
    let definePropertyResult1 = defineProperty(exports, key10018, obj1);
    continue;
  }
  closure_3 = require(1031);
  const _module = require(1040);
  const _module1 = require(706);
  const _module2 = require(1047);
  const _module3 = require(1052);
  closure_4 = require(897);
  const obj4 = { resolveHref: _module1.resolveHref, Menu: _module.LinkMenu, Trigger: _module.LinkTrigger, Preview: _module.LinkPreview, MenuAction: _module.LinkMenuAction, AppleZoom: _module2.LinkAppleZoom, AppleZoomTarget: _module3.LinkAppleZoomTarget };
  closure_5 = Object.assign(function Link() {
  var arg0;

  const obj = {};
  const jsx = closure_2().jsx;
  const ExpoLink = closure_3.ExpoLink;
  HermesBuiltin.arraySpread(obj, arg0);
  return jsx(ExpoLink, obj);

}, obj4);
}
