module.exports = function f869(global, require, importDefault, importAll, module, exports, dependencyMap) {
  const obj = {};
  Object.defineProperty(obj, "CompositionContext", { get: function CompositionContext() {

  return closure_1.CompositionContext;

}, set: undefined });
  Object.defineProperty(obj, "mergeOptions", { get: function mergeOptions() {

  return closure_0.mergeOptions;

}, set: undefined });
  Object.defineProperty(obj, "useCompositionOption", { get: function useCompositionOption() {

  return closure_1.useCompositionOption;

}, set: undefined });
  Object.defineProperty(obj, "useCompositionRegistry", { get: function useCompositionRegistry() {

  return closure_1.useCompositionRegistry;

}, set: undefined });
  for (const key10019 in obj) {
    let tmp2 = key10019;
    let _Object = Object;
    let obj1 = { enumerable: true, get: null };
    let _Object2 = Object;
    obj1.get = Object.getOwnPropertyDescriptor(obj, key10019).get;
    let definePropertyResult1 = defineProperty(exports, key10019, obj1);
    continue;
  }
  closure_0 = require(868);
  closure_1 = require(869);
}
