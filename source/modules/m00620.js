module.exports = function f622(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp7;
  let tmp9;
  const _Object = Object;
  const obj = { enumerable: true, get() {

  return closure_0.default;

} };
  _Object.defineProperty(exports, "GlassView", obj);
  const obj1 = { enumerable: true, get() {

  return closure_1.default;

} };
  Object.defineProperty(exports, "GlassContainer", obj1);
  const obj7 = { enumerable: true, get() {

  return closure_2.isLiquidGlassAvailable;

} };
  Object.defineProperty(exports, "isLiquidGlassAvailable", obj7);
  const obj8 = { enumerable: true, get() {

  return closure_3.isGlassEffectAPIAvailable;

} };
  Object.defineProperty(exports, "isGlassEffectAPIAvailable", obj8);
  const _module = require(621);
  if (!_module) {
    const obj9 = { default: null };
    obj9.default = _module;
    tmp7 = obj9;
  } else {
    tmp7 = _module;
  }
  closure_0 = tmp7;
  const _module1 = require(622);
  if (!_module1) {
    const obj10 = { default: null };
    obj10.default = _module1;
    tmp9 = obj10;
  } else {
    tmp9 = _module1;
  }
  closure_1 = tmp9;
  closure_2 = require(623);
  closure_3 = require(624);
}
