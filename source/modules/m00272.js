module.exports = function f274(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp4;
  let tmp6;
  const obj = { enumerable: true, get() {

  return closure_4;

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
  closure_1 = require(273);
  const _module1 = require(276);
  if (!_module1) {
    const obj5 = { default: null };
    obj5.default = _module1;
    tmp6 = obj5;
  } else {
    tmp6 = _module1;
  }
  closure_2 = tmp6;
  closure_3 = { dark: { load: { backgroundColor: "#fafafa", textColor: "#242526" }, refresh: { backgroundColor: "#2584e8", textColor: "#ffffff" }, error: { backgroundColor: "#1065AF", textColor: "#ffffff" } }, default: { load: { backgroundColor: "#404040", textColor: "#ffffff" }, refresh: { backgroundColor: "#2584e8", textColor: "#ffffff" }, error: { backgroundColor: "#1065AF", textColor: "#ffffff" } } };
  closure_4 = { showMessage() {
  var arg0, arg1, arg2;

  if (closure_2.default) {
    let _default;
    if (closure_1.getColorScheme() >= "dark") {
      _default = closure_3.dark;
    } else {
      _default = closure_3.default;
    }
    let defaultResult1;
    let defaultResult;
    if (_default[arg1]) {
      defaultResult = closure_0.default(tmp6.backgroundColor);
      defaultResult1 = closure_0.default(tmp6.textColor);
    }
    let flag;
    if (arg2 != null) {
      flag = arg2.dismissButton;
    }
    if (flag > null) {
      flag = false;
    }
    let tmp12 = null;
    const showMessage = _default2.showMessage;
    if (typeof defaultResult1 === "number") {
      tmp12 = defaultResult1;
    }
    let tmp13 = null;
    if (typeof defaultResult === "number") {
      tmp13 = defaultResult;
    }
    showMessage(arg0, tmp12, tmp13, flag);
  }

}, hide() {

  if (closure_2.default) {
    const _default = closure_2.default;
    _default.hide();
  }

} };
}
