module.exports = function f707(global, require, importDefault, importAll, module, exports, dependencyMap) {
  const obj = {};
  Object.defineProperty(obj, "ROUTER_BACK_TYPE", { get: function ROUTER_BACK_TYPE() {

  return closure_3;

}, set: undefined });
  Object.defineProperty(obj, "ROUTER_DISMISS_ALL_TYPE", { get: function ROUTER_DISMISS_ALL_TYPE() {

  return closure_1;

}, set: undefined });
  Object.defineProperty(obj, "ROUTER_DISMISS_TYPE", { get: function ROUTER_DISMISS_TYPE() {

  return closure_2;

}, set: undefined });
  Object.defineProperty(obj, "ROUTER_LINK_TYPE", { get: function ROUTER_LINK_TYPE() {

  return closure_0;

}, set: undefined });
  Object.defineProperty(obj, "ROUTER_SET_PARAMS_TYPE", { get: function ROUTER_SET_PARAMS_TYPE() {

  return closure_4;

}, set: undefined });
  for (const key10021 in obj) {
    let tmp2 = key10021;
    let _Object = Object;
    let obj1 = { enumerable: true, get: null };
    let _Object2 = Object;
    obj1.get = Object.getOwnPropertyDescriptor(obj, key10021).get;
    let definePropertyResult1 = defineProperty(exports, key10021, obj1);
    continue;
  }
  closure_0 = "$$router_link";
  closure_1 = "$$router_dismissAll";
  closure_2 = "$$router_dismiss";
  closure_3 = "$$router_goBack";
  closure_4 = "$$router_setParams";
}
