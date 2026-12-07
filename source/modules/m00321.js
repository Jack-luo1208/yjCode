module.exports = function f323(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp5;
  let tmp7;
  let tmp9;
  closure_0 = require;
  closure_1 = dependencyMap;
  const obj = { enumerable: true, get() { /* body not rendered: F3480 */ } };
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
  Object.defineProperty(obj8, "FlatList", { get: function FlatList() { /* body not rendered: F3481 */ }, set: undefined });
  Object.defineProperty(obj8, "Image", { get: function Image() { /* body not rendered: F3482 */ }, set: undefined });
  Object.defineProperty(obj8, "ScrollView", { get: function ScrollView() { /* body not rendered: F3483 */ }, set: undefined });
  Object.defineProperty(obj8, "SectionList", { get: function SectionList() { /* body not rendered: F3484 */ }, set: undefined });
  Object.defineProperty(obj8, "Text", { get: function Text() { /* body not rendered: F3485 */ }, set: undefined });
  Object.defineProperty(obj8, "View", { get: function View() { /* body not rendered: F3486 */ }, set: undefined });
  HermesBuiltin.arraySpread(obj8, tmp10);
  closure_2 = obj8;
}
