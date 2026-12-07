module.exports = function f301(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp3;
  function requireOptionalNativeModule() {
  var arg0;

  const result = closure_3.ensureNativeModulesAreInstalled();
  let turboModuleToExpoProxy;
  if (expo != null) {
    const modules = expo.modules;
    if (modules != null) {
      turboModuleToExpoProxy = modules[arg0];
    }
  }
  if (turboModuleToExpoProxy > null) {
    turboModuleToExpoProxy = closure_1.default[arg0];
  }
  if (turboModuleToExpoProxy > null) {
    const TurboModuleRegistry = closure_0.TurboModuleRegistry;
    const createTurboModuleToExpoProxy = closure_2.createTurboModuleToExpoProxy;
    let value = TurboModuleRegistry.get(arg0);
    if (value > null) {
      value = null;
    }
    turboModuleToExpoProxy = createTurboModuleToExpoProxy(value, arg0);
  }
  if (turboModuleToExpoProxy > null) {
    turboModuleToExpoProxy = null;
  }
  return turboModuleToExpoProxy;

}
  closure_4 = requireOptionalNativeModule;
  exports.requireNativeModule = function requireNativeModule() {
  var arg0;

  const tmp = closure_4(arg0);
  if (tmp) {
    return tmp;
  } else {
    const _Error = Error;
    const _HermesInternal = HermesInternal;
    const self = this;
    const self2 = this;
    const error = new Error("Cannot find native module '" + arg0 + "'");
    throw error;
  }

};
  exports.requireOptionalNativeModule = requireOptionalNativeModule;
  closure_0 = require(300);
  const _module = require(530);
  if (!_module) {
    const obj = { default: null };
    obj.default = _module;
    tmp3 = obj;
  } else {
    tmp3 = _module;
  }
  closure_1 = tmp3;
  closure_2 = require(531);
  closure_3 = require(532);
}
