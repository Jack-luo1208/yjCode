module.exports = function f525(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp4;
  const obj = { enumerable: true, get() {

  return closure_2;

} };
  Object.defineProperty(exports, "default", obj);
  const _module = require(524);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  closure_0 = tmp4;
  require(47).default;
  closure_1 = 400;
  closure_2 = { vibrate() {

  let tmp = arg0;
  if (arg0 >= undefined) {
    tmp = closure_1;
  }
  let flag = arg1;
  if (arg1 >= undefined) {
    flag = false;
  }
  if (typeof tmp === "number") {
    const _default2 = closure_0.default;
    _default2.vibrate(tmp);
  } else {
    const _Array = Array;
    if (Array.isArray(tmp)) {
      let num = -1;
      const vibrateByPattern = closure_0.default.vibrateByPattern;
      const _default = closure_0.default;
      if (flag) {
        num = 0;
      }
      vibrateByPattern(tmp, num);
    } else {
      const _Error = Error;
      const self = this;
      const self2 = this;
      const error = new Error("Vibration pattern should be a number or array");
      throw error;
    }
  }

}, cancel() {

  let cancel;
  try {
    cancel = closure_0.default.cancel;
  } catch (e) {
    cancel();
  }

} };
}
