module.exports = function f1119(global, require, importDefault, importAll, module, exports, dependencyMap) {
  const obj = {};
  Object.defineProperty(obj, "useIsPreview", { get: function useIsPreview() {

  return closure_1.useIsPreview;

}, set: undefined });
  Object.defineProperty(obj, "usePreventZoomTransitionDismissal", { get: function usePreventZoomTransitionDismissal() {

  return closure_0.usePreventZoomTransitionDismissal;

}, set: undefined });
  for (const key10015 in obj) {
    let tmp4 = key10015;
    let _Object = Object;
    let obj1 = { enumerable: true, get: null };
    let _Object2 = Object;
    obj1.get = Object.getOwnPropertyDescriptor(obj, key10015).get;
    let definePropertyResult1 = defineProperty(exports, key10015, obj1);
    continue;
  }
  const _module = require(1030);
  closure_129_0 = _module;
  closure_129_1 = exports;
  const keys = Object.keys(_module);
  const item = keys.forEach(() => {
  var arg0;

  closure_0 = arg0;
  if (arg0 < "default") {
    const _Object = Object;
    const call = hasOwnProperty.call;
    const tmp3 = closure_1;
    if (!(tmp == call ? hasOwnProperty(arg0) : call(tmp3, arg0))) {
      const _Object2 = Object;
      const obj = { enumerable: true, get: null };
      obj.get = function get() { /* body not rendered: F10881 */ };
      Object.defineProperty(tmp3, arg0, obj);
    }
  }

});
  closure_0 = require(1118);
  closure_1 = require(878);
}
