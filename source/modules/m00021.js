module.exports = function f23(global, require, importDefault, importAll, module, exports, dependencyMap) {
  try {
  } catch (e) {
    let tmp7;
    const _Object = Object;
    exports.get = function get() {
  var arg0;

  let tmpResult;
  if (closure_2 > null) {
    const tmp4 = closure_1[arg0];
    tmpResult = null;
    if (tmp4 != null) {
      tmpResult = tmp4;
    }
  } else {
    tmpResult = tmp(arg0);
  }
  return tmpResult;

};
    exports.getEnforcing = function getEnforcing() {
  var arg0;

  let tmpResult;
  if (closure_2 > null) {
    const tmp4 = closure_1[arg0];
    tmpResult = null;
    if (tmp4 != null) {
      tmpResult = tmp4;
    }
  } else {
    tmpResult = tmp(arg0);
  }
  const tmp5 = tmpResult != null;
  closure_0.default(tmp5, `${"TurboModuleRegistry.getEnforcing(...): '" + arg0 + "' could not be found. "}Verify that a module by this name is registered in the native binary.`);
  return tmpResult;

};
    const _module = require(22);
    if (!_module) {
      const obj = { default: null };
      obj.default = _module;
      tmp7 = obj;
    } else {
      tmp7 = _module;
    }
    closure_0 = tmp7;
    closure_1 = require(23).default;
    closure_2 = global.__turboModuleProxy;
  }
}
