module.exports = function f532(global, require, importDefault, importAll, module, exports, dependencyMap) {
  const obj = { enumerable: true, get() {

  return closure_6;

} };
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
    const item = keys.forEach(function() {
  var arg0;

  closure_0 = arg0;
  let obj = closure_5[closure_2][arg0];
  const tmp = closure_4;
  const tmp2 = closure_5;
  if (!obj) {
    obj = {};
  }
  tmp[arg0] = obj;
  const arr = tmp2[closure_3][arg0];
  const item = arr.forEach(function() { /* body not rendered: F8512 */ });

});
  }
  closure_6 = obj1;
}
