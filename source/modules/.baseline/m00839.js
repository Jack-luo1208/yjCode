module.exports = function f841(global, require, importDefault, importAll, module, exports, dependencyMap) {
  try {
    closure_0 = require;
    closure_1 = dependencyMap;
  } catch (e) {
    closure_2 = function _jsxruntime() { /* body not rendered: F5970 */ };
    closure_3 = function _reactnative() { /* body not rendered: F5971 */ };
    closure_5 = function HeaderBackground() { /* body not rendered: F5972 */ };
    const _Object = Object;
    const _Object2 = Object;
    const obj = { enumerable: true, get: null };
    obj.get = function get() { /* body not rendered: F5973 */ };
    Object.defineProperty(exports, "HeaderBackground", obj);
    closure_4 = require(633);
    const StyleSheet = closure_3().StyleSheet;
    const obj1 = { container: null };
    const obj8 = { flex: 1 };
    const create = StyleSheet.create;
    const Platform = closure_3().Platform;
    const obj9 = { android: null, ios: null, default: null };
    obj9.android = { elevation: 4 };
    const obj10 = { shadowOpacity: 0.3, shadowRadius: 0, shadowOffset: null };
    const size = { width: 0, height: null };
    const select = Platform.select;
    size.height = closure_3().StyleSheet.hairlineWidth;
    obj10.shadowOffset = size;
    obj9.ios = obj10;
    const obj11 = { borderBottomWidth: null };
    obj11.borderBottomWidth = closure_3().StyleSheet.hairlineWidth;
    obj9.default = obj11;
    HermesBuiltin.arraySpread(obj8, select(obj9));
    obj1.container = obj8;
    closure_6 = create(obj1);
  }
}
