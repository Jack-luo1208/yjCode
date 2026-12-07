module.exports = function f42(global, require, importDefault, importAll, module, exports, dependencyMap) {
  try {
    closure_2 = function getExtendedError() {
  var arg0, arg1;

  let syntheticError = arg0;
  if (!(arg0 instanceof Error)) {
    if (typeof arg0 === "string") {
      const self = this;
      const self2 = this;
      syntheticError = new closure_0.SyntheticError(arg0);
    } else {
      const self3 = this;
      const self4 = this;
      syntheticError = new closure_0.SyntheticError("Unspecified error");
    }
  }
  syntheticError.componentStack = arg1.componentStack;
  syntheticError.isComponentError = true;

};
  } catch (e) {
    let tmp7;
    const _Object = Object;
    exports.onUncaughtError = function onUncaughtError() {
  var arg0, arg1;

  const _default = closure_1.default;
  _default.handleException(closure_2(arg0, arg1), true);

};
    exports.onCaughtError = function onCaughtError() {
  var arg0, arg1;

  const _default = closure_1.default;
  _default.handleException(closure_2(arg0, arg1), false);

};
    exports.onRecoverableError = function onRecoverableError() {
  var arg0, arg1;

  console.warn(closure_2(arg0, arg1));

};
    const _module = require(41);
    closure_0 = _module;
    if (!_module) {
      const obj = { default: null };
      obj.default = _module;
      tmp7 = obj;
    } else {
      tmp7 = _module;
    }
    closure_1 = tmp7;
    const _module1 = require(50);
  }
}
