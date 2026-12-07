module.exports = function f968(global, require, importDefault, importAll, module, exports, dependencyMap) {
  const obj = {};
  Object.defineProperty(obj, "DEFAULT_DESTRUCTIVE_COLOR", { get: function DEFAULT_DESTRUCTIVE_COLOR() {

  return closure_3;

}, set: undefined });
  Object.defineProperty(obj, "DEFAULT_TOOLBAR_BACKGROUND_COLOR", { get: function DEFAULT_TOOLBAR_BACKGROUND_COLOR() {

  return closure_2;

}, set: undefined });
  Object.defineProperty(obj, "DEFAULT_TOOLBAR_TINT_COLOR", { get: function DEFAULT_TOOLBAR_TINT_COLOR() {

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
  closure_0 = require(967);
  closure_1 = function DEFAULT_TOOLBAR_TINT_COLOR() {

  return closure_0.Color.android.dynamic.onSurface;

};
  closure_2 = function DEFAULT_TOOLBAR_BACKGROUND_COLOR() {

  return closure_0.Color.android.dynamic.surfaceContainer;

};
  closure_3 = function DEFAULT_DESTRUCTIVE_COLOR() {

  return closure_0.Color.android.material.error;

};
}
