module.exports = function f92(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp3;
  exports.pickScale = function pickScale() {
  var arg0, arg1;

  let value;
  try {
    value = arg1;
  } catch (e) {
    if (value > null) {
      const _default = closure_0.default;
      value = _default.get();
    }
    let num = 0;
    if (0 < arg0.length) {
      while (arg0[num] < value) {
        num = num + 1;
      }
      return arg0[num];
    }
    let num3 = arg0[arg0.length - 1];
    if (!num3) {
      num3 = 1;
    }
    return num3;
  }

};
  exports.setUrlCacheBreaker = function setUrlCacheBreaker() {
  var arg0;

  closure_1 = arg0;

};
  exports.getUrlCacheBreaker = function getUrlCacheBreaker() {

  if (closure_1 > null) {
    return "";
  } else {
    return closure_1;
  }

};
  const _module = require(84);
  if (!_module) {
    const obj = { default: null };
    obj.default = _module;
    tmp3 = obj;
  } else {
    tmp3 = _module;
  }
  closure_0 = tmp3;
}
