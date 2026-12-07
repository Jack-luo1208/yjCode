module.exports = function f715(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_1 = function unstable_enablePerformanceIntegration() {

  closure_0 = true;

};
  closure_2 = function isEnabled() {

  return closure_0;

};
  const obj = {};
  Object.defineProperty(obj, "isEnabled", { get: function isEnabled() {

  return closure_2;

}, set: undefined });
  Object.defineProperty(obj, "unstable_enablePerformanceIntegration", { get: function unstable_enablePerformanceIntegration() {

  return closure_1;

}, set: undefined });
  for (const key10017 in obj) {
    let tmp2 = key10017;
    let _Object = Object;
    let obj1 = { enumerable: true, get: null };
    let _Object2 = Object;
    obj1.get = Object.getOwnPropertyDescriptor(obj, key10017).get;
    let definePropertyResult1 = defineProperty(exports, key10017, obj1);
    continue;
  }
  closure_0 = false;
}
