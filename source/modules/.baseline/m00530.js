module.exports = function f532(global, require, importDefault, importAll, module, exports, dependencyMap) {
  const obj = { enumerable: true, get() { /* body not rendered: F4548 */ } };
  Object.defineProperty(exports, "default", obj);
  const NativeModules = require(300).NativeModules;
  let NativeUnimoduleProxy;
  if (NativeModules != null) {
    NativeUnimoduleProxy = NativeModules.NativeUnimoduleProxy;
  }
  closure_0 = NativeUnimoduleProxy;
  const expo = global.expo;
  let NativeModulesProxy;
  if (expo != null) {
    const modules = expo.modules;
    if (modules != null) {
      NativeModulesProxy = modules.NativeModulesProxy;
    }
  }
  closure_1 = NativeModulesProxy;
  closure_2 = "modulesConstants";
  closure_3 = "exportedMethods";
  const obj1 = {};
  closure_4 = obj1;
  if (NativeUnimoduleProxy) {
    if (NativeModulesProxy > null) {
      NativeModulesProxy = NativeUnimoduleProxy;
    }
    closure_5 = NativeModulesProxy;
    const _Object = Object;
    const keys = Object.keys(NativeModulesProxy.exportedMethods);
    const item = keys.forEach(function() { /* body not rendered: F4549 */ });
  }
  closure_6 = obj1;
}
