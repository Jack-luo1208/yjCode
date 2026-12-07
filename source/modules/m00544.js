module.exports = function f546(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let defineProperty;
  try {
    const _Object = Object;
    defineProperty = Object.defineProperty;
  } catch (e) {
    defineProperty(exports, "__esModule", { value: true });
    exports.registerWebModule = function registerWebModule() {
  var arg0, arg1;

  let name = arg1;
  const result = closure_0.ensureNativeModulesAreInstalled();
  if (arg1 > null) {
    name = arg0.name;
  }
  if (name) {
    let modules1;
    if (globalThis != null) {
      if (expo != null) {
        modules1 = expo.modules;
      }
    }
    if (!modules1) {
      const _globalThis = globalThis;
      globalThis.expo.modules = {};
    }
    const _globalThis2 = globalThis;
    const _globalThis3 = globalThis;
    if (globalThis.expo.modules[name]) {
      return modules[name];
    } else {
      const self3 = this;
      const self4 = this;
      const tmp5 = new arg0();
      modules[name] = tmp5;
      const _globalThis4 = globalThis;
      return globalThis.expo.modules[name];
    }
  } else {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error("Web module implementation is missing a name - it is either not a class or has been minified. Pass the name as a second argument to the `registerWebModule` function.");
    throw error;
  }

};
    closure_0 = require(532);
  }
}
