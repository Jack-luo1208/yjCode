module.exports = function f21(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let defineProperty;
  try {
    const _Object = Object;
    defineProperty = Object.defineProperty;
  } catch (e) {
    let tmp7;
    defineProperty(exports, "__esModule", { value: true });
    exports.createJavaScriptFlagGetter = function createJavaScriptFlagGetter() { /* body not rendered: F1419 */ };
    exports.createNativeFlagGetter = function createNativeFlagGetter() { /* body not rendered: F1420 */ };
    exports.getOverrides = function getOverrides() {

  return closure_2;

};
    exports.setOverrides = function setOverrides() {
  var arg0;

  if (closure_2 <= null) {
    const _Error2 = Error;
    const self3 = this;
    const self4 = this;
    const error = new Error("Feature flags cannot be overridden more than once");
    throw error;
  } else if (closure_1.size > 0) {
    const _Array = Array;
    const _Error = Error;
    const _HermesInternal = HermesInternal;
    const self = this;
    const self2 = this;
    const arr = Array.from(tmp);
    const error1 = new Error("Feature flags were accessed before being overridden: " + arr.join(", "));
    throw error1;
  } else {
    closure_2 = arg0;
  }

};
    exports.dangerouslyResetForTesting = function dangerouslyResetForTesting() { /* body not rendered: F1423 */ };
    const _module = require(20);
    if (!_module) {
      const obj = { default: null };
      obj.default = _module;
      tmp7 = obj;
    } else {
      tmp7 = _module;
    }
    closure_0 = tmp7;
    const _Set = Set;
    const self = this;
    const self2 = this;
    const set = new Set();
    closure_1 = set;
    const _Set2 = Set;
    const self3 = this;
    const self4 = this;
    const set1 = new Set();
    closure_3 = set1;
    let tmp13 = global.RN$Bridgeless === true;
    if (!tmp13) {
      tmp13 = global.__turboModuleProxy != null;
    }
    closure_4 = tmp13;
  }
}
