module.exports = function f845(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = require;
  closure_1 = dependencyMap;
  closure_2 = function _jsxruntime() { /* body not rendered: F5985 */ };
  closure_3 = function _reactnative() { /* body not rendered: F5986 */ };
  closure_5 = function HeaderTitle() { /* body not rendered: F5987 */ };
  const obj = { enumerable: true, get() { /* body not rendered: F5988 */ } };
  Object.defineProperty(exports, "HeaderTitle", obj);
  closure_4 = require(633);
  const StyleSheet = closure_3().StyleSheet;
  const obj1 = { title: null };
  const create = StyleSheet.create;
  const Platform = closure_3().Platform;
  obj1.title = Platform.select({ ios: { fontSize: 17 }, android: { fontSize: 20 }, default: { fontSize: 18 } });
  closure_6 = create(obj1);
}
