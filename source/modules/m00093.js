module.exports = function f95(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp4;
  closure_2 = function processColorElement() {
  var arg0;

  const defaultResult = closure_0.default(arg0);
  if (defaultResult > null) {
    const _console = console;
    console.error("Invalid value in color array:", arg0);
    return closure_1;
  } else {
    return defaultResult;
  }

};
  const obj = { enumerable: true, get() {

  return closure_3;

} };
  Object.defineProperty(exports, "default", obj);
  const _module = require(62);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  closure_0 = tmp4;
  closure_1 = 0;
  closure_3 = function processColorArray() {
  var arg0;

  let mapped = null;
  if (arg0 != null) {
    mapped = arg0.map(closure_2);
  }
  return mapped;

};
}
