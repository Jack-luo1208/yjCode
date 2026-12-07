module.exports = function f118(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let defineProperty;
  try {
    const _Object = Object;
    defineProperty = Object.defineProperty;
  } catch (e) {
    let tmp8;
    defineProperty(exports, "__esModule", { value: true });
    const _Object2 = Object;
    const obj = { enumerable: true, get: null };
    obj.get = function get() {

  return closure_2;

};
    Object.defineProperty(exports, "default", obj);
    const _module = require(41);
    closure_0 = _module;
    if (!_module) {
      const obj1 = { default: null };
      obj1.default = _module;
      tmp8 = obj1;
    } else {
      tmp8 = _module;
    }
    closure_1 = tmp8;
    const obj4 = { showErrorDialog: null };
    obj4.showErrorDialog = function showErrorDialog() {
  var arg0;

  const error = arg0.error;
  let syntheticError = error;
  const componentStack = arg0.componentStack;
  if (!(error instanceof Error)) {
    if (typeof error === "string") {
      const self = this;
      const self2 = this;
      syntheticError = new closure_0.SyntheticError(error);
    } else {
      const self3 = this;
      const self4 = this;
      syntheticError = new closure_0.SyntheticError("Unspecified error");
    }
  }
  syntheticError.componentStack = componentStack;
  syntheticError.isComponentError = true;
  const _default = closure_1.default;
  _default.handleException(syntheticError, false);

};
    closure_2 = obj4;
  }
}
