module.exports = function f917(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = require;
  closure_1 = dependencyMap;
  closure_2 = function _reactnative() {

  const tmp = closure_0(closure_1[0]);
  closure_129_0 = tmp;
  closure_2 = function _reactnative() {

  return closure_0;

};
  return tmp;

};
  const obj = {};
  Object.defineProperty(obj, "FadeSpec", { get: function FadeSpec() {

  return closure_3;

}, set: undefined });
  Object.defineProperty(obj, "ShiftSpec", { get: function ShiftSpec() {

  return closure_4;

}, set: undefined });
  for (const key10018 in obj) {
    let tmp2 = key10018;
    let _Object = Object;
    let obj1 = { enumerable: true, get: null };
    let _Object2 = Object;
    obj1.get = Object.getOwnPropertyDescriptor(obj, key10018).get;
    let definePropertyResult1 = defineProperty(exports, key10018, obj1);
    continue;
  }
  const obj7 = { animation: "timing", config: null };
  const obj8 = { duration: 150 };
  Object.defineProperty(obj8, "easing", { get: function easing() {

  const Easing = closure_2().Easing;
  return Easing.in(closure_2().Easing.linear);

}, set: undefined });
  obj7.config = obj8;
  closure_3 = obj7;
  const obj9 = { animation: "timing", config: null };
  const obj10 = { duration: 150 };
  Object.defineProperty(obj10, "easing", { get: function easing() {

  const Easing = closure_2().Easing;
  return Easing.inOut(closure_2().Easing.ease);

}, set: undefined });
  obj9.config = obj10;
  closure_4 = obj9;
}
