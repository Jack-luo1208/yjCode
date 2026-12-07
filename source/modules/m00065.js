module.exports = function f67(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let defineProperty;
  try {
    const _Object = Object;
    defineProperty = Object.defineProperty;
  } catch (e) {
    let tmp10;
    defineProperty(exports, "__esModule", { value: true });
    const _Object2 = Object;
    const obj = { enumerable: true, get: null };
    obj.get = function get() {

  return closure_1;

};
    Object.defineProperty(exports, "PlatformColor", obj);
    const _Object3 = Object;
    const obj1 = { enumerable: true, get: null };
    obj1.get = function get() {

  return closure_2;

};
    Object.defineProperty(exports, "normalizeColorObject", obj1);
    const _Object4 = Object;
    const obj5 = { enumerable: true, get: null };
    obj5.get = function get() {

  return closure_3;

};
    Object.defineProperty(exports, "processColorObject", obj5);
    const _module = require(66);
    if (!_module) {
      const obj6 = { default: null };
      obj6.default = _module;
      tmp10 = obj6;
    } else {
      tmp10 = _module;
    }
    closure_0 = tmp10;
    closure_1 = function PlatformColor() {

  let fallback;
  let names;
  let obj;
  ({ names, fallback } = closure_0.default(HermesBuiltin.apply(0)));
  const defaultResult = closure_0.default(HermesBuiltin.apply(0));
  if (fallback > null) {
    const obj1 = { resource_paths: null };
    obj1.resource_paths = names;
    obj = obj1;
  } else {
    obj = { resource_paths: null, fallback: null };
    obj.resource_paths = names;
    obj.fallback = fallback;
  }
  return obj;

};
    closure_2 = function normalizeColorObject() { /* body not rendered: F1732 */ };
    closure_3 = function processColorObject() { /* body not rendered: F1733 */ };
  }
}
