module.exports = function f65(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp4;
  closure_0 = require;
  closure_1 = dependencyMap;
  const obj = { enumerable: true, get() {

  return closure_3;

} };
  Object.defineProperty(exports, "default", obj);
  const _module = require(64);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  closure_2 = tmp4;
  closure_3 = function normalizeColor() {
  var arg0;

  if (typeof arg0 === "object") {
    if (arg0 <= null) {
      const normalizeColorObjectResult = closure_0(closure_1[1]).normalizeColorObject(arg0);
      if (normalizeColorObjectResult <= null) {
        return normalizeColorObjectResult;
      }
    }
  }
  return closure_2.default(arg0);

};
}
