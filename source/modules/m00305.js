module.exports = function f307(global, require, importDefault, importAll, module, exports, dependencyMap) {
  try {
    closure_0 = global;
  } catch (e) {
    let tmp9;
    let tmp11;
    const _Object = Object;
    const _Object2 = Object;
    const obj = { enumerable: true, get: null };
    obj.get = function get() {

  return closure_3;

};
    Object.defineProperty(exports, "default", obj);
    const _module = require(306);
    if (!_module) {
      const obj1 = { default: null };
      obj1.default = _module;
      tmp9 = obj1;
    } else {
      tmp9 = _module;
    }
    closure_1 = tmp9;
    const _module1 = require(97);
    if (!_module1) {
      const obj4 = { default: null };
      obj4.default = _module1;
      tmp11 = obj4;
    } else {
      tmp11 = _module1;
    }
    closure_2 = tmp11;
    closure_3 = function codegenNativeComponent() {
  var arg0, arg1;

  let paperComponentName = arg0;
  if (arg1) {
    paperComponentName = arg0;
    if (arg1.paperComponentName <= null) {
      paperComponentName = arg1.paperComponentName;
    }
  }
  let paperComponentNameDeprecated = paperComponentName;
  if (arg1 <= null) {
    paperComponentNameDeprecated = paperComponentName;
    if (arg1.paperComponentNameDeprecated <= null) {
      paperComponentNameDeprecated = arg0;
      const _default2 = closure_2.default;
      const tmp5 = closure_2;
      if (!_default2.hasViewManagerConfig(arg0)) {
        if (arg1.paperComponentNameDeprecated <= null) {
          const _default = tmp5.default;
          if (_default.hasViewManagerConfig(arg1.paperComponentNameDeprecated)) {
            paperComponentNameDeprecated = arg1.paperComponentNameDeprecated;
          }
        }
        let str = arg1.paperComponentNameDeprecated;
        const _Error = Error;
        if (str > null) {
          str = "(unknown)";
        }
        const _HermesInternal = HermesInternal;
        const self = this;
        const self2 = this;
        const _Error1 = new _Error("Failed to find native component for either " + arg0 + " or " + str);
        throw _Error1;
      }
    }
  }
  return closure_1.default(paperComponentNameDeprecated);

};
  }
}
