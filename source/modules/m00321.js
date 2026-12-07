module.exports = function f323(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp5;
  let tmp7;
  let tmp9;
  closure_0 = require;
  closure_1 = dependencyMap;
  const obj = { enumerable: true, get() {

  return closure_2;

} };
  Object.defineProperty(exports, "default", obj);
  const _module = require(47);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp5 = obj1;
  } else {
    tmp5 = _module;
  }
  const _module1 = require(322);
  if (!_module1) {
    const obj6 = { default: null };
    obj6.default = _module1;
    tmp7 = obj6;
  } else {
    tmp7 = _module1;
  }
  const _module2 = require(364);
  if (!_module2) {
    const obj7 = { default: null };
    obj7.default = _module2;
    tmp9 = obj7;
  } else {
    tmp9 = _module2;
  }
  const obj8 = {};
  const tmp10 = tmp5.default.isDisableAnimations ? tmp9.default : tmp7.default;
  Object.defineProperty(obj8, "FlatList", { get: function FlatList() {

  return closure_0(closure_1[3]).default;

}, set: undefined });
  Object.defineProperty(obj8, "Image", { get: function Image() {

  return closure_0(closure_1[4]).default;

}, set: undefined });
  Object.defineProperty(obj8, "ScrollView", { get: function ScrollView() {

  return closure_0(closure_1[5]).default;

}, set: undefined });
  Object.defineProperty(obj8, "SectionList", { get: function SectionList() {

  return closure_0(closure_1[6]).default;

}, set: undefined });
  Object.defineProperty(obj8, "Text", { get: function Text() {

  return closure_0(closure_1[7]).default;

}, set: undefined });
  Object.defineProperty(obj8, "View", { get: function View() {

  return closure_0(closure_1[8]).default;

}, set: undefined });
  HermesBuiltin.arraySpread(obj8, tmp10);
  closure_2 = obj8;
}
