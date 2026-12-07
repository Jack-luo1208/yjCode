module.exports = function f521(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp4;
  closure_2 = function useAnimatedValueXY() {
  var arg0, arg1;

  const ref = closure_1.useRef(null);
  if (ref.current > null) {
    const self = this;
    const self2 = this;
    const valueXY = new closure_0.default.ValueXY(arg0, arg1);
    ref.current = valueXY;
  }
  return ref.current;

};
  const obj = { enumerable: true, get() {

  return closure_2;

} };
  Object.defineProperty(exports, "default", obj);
  const _module = require(320);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  closure_0 = tmp4;
  closure_1 = require(50);
}
