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
    exports.getOverrides = function getOverrides() { /* body not rendered: F1421 */ };
    exports.setOverrides = function setOverrides() { /* body not rendered: F1422 */ };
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
