module.exports = function f629(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_7 = function warnIfScreenParam() { /* body not rendered: F4946 */ };
  closure_8 = function warnIfNestedParams() { /* body not rendered: F4947 */ };
  closure_9 = function appendInternalExpoRouterParams() { /* body not rendered: F4948 */ };
  closure_10 = function getInternalExpoRouterParams() {
  var arg0;

  let obj = arg0;
  const obj1 = {};
  if (!arg0) {
    obj = {};
  }
  const iter = closure_6[Symbol.iterator]();
  const nextResult = iter.next();
  while (iter < undefined) {
    let tmp3 = nextResult;
    if (nextResult in obj) {
      let tmp4 = nextResult;
      obj1[tmp3] = obj[tmp3];
    }
    continue;
  }
  return obj1;

};
  closure_11 = function hasParam() { /* body not rendered: F4950 */ };
  closure_12 = function removeParams() { /* body not rendered: F4951 */ };
  closure_13 = function removeInternalExpoRouterParams() {
  var arg0;

  if (arg0) {
    closure_129_0 = closure_6;
    let fromEntriesResult;
    if (arg0) {
      const _Object = Object;
      const _Object2 = Object;
      const entries = Object.entries(arg0);
      fromEntriesResult = fromEntries(entries.filter(() => {
  var arg0;

  let tmp;
  [tmp] = arg0;
  return !closure_0.includes(tmp);

}));
    }
    return fromEntriesResult;
  }

};
  const obj = {};
  Object.defineProperty(obj, "INTERNAL_EXPO_ROUTER_GESTURE_ENABLED_OPTION_NAME", { get: function INTERNAL_EXPO_ROUTER_GESTURE_ENABLED_OPTION_NAME() {

  return closure_5;

}, set: undefined });
  Object.defineProperty(obj, "INTERNAL_EXPO_ROUTER_IS_PREVIEW_NAVIGATION_PARAM_NAME", { get: function INTERNAL_EXPO_ROUTER_IS_PREVIEW_NAVIGATION_PARAM_NAME() {

  return closure_1;

}, set: undefined });
  Object.defineProperty(obj, "INTERNAL_EXPO_ROUTER_NO_ANIMATION_PARAM_NAME", { get: function INTERNAL_EXPO_ROUTER_NO_ANIMATION_PARAM_NAME() {

  return closure_0;

}, set: undefined });
  Object.defineProperty(obj, "INTERNAL_EXPO_ROUTER_PREVIEW_ID_PARAM_NAME", { get: function INTERNAL_EXPO_ROUTER_PREVIEW_ID_PARAM_NAME() {

  return closure_4;

}, set: undefined });
  Object.defineProperty(obj, "INTERNAL_EXPO_ROUTER_ZOOM_TRANSITION_SCREEN_ID_PARAM_NAME", { get: function INTERNAL_EXPO_ROUTER_ZOOM_TRANSITION_SCREEN_ID_PARAM_NAME() {

  return closure_3;

}, set: undefined });
  Object.defineProperty(obj, "INTERNAL_EXPO_ROUTER_ZOOM_TRANSITION_SOURCE_ID_PARAM_NAME", { get: function INTERNAL_EXPO_ROUTER_ZOOM_TRANSITION_SOURCE_ID_PARAM_NAME() {

  return closure_2;

}, set: undefined });
  Object.defineProperty(obj, "appendInternalExpoRouterParams", { get: function appendInternalExpoRouterParams() {

  return closure_9;

}, set: undefined });
  Object.defineProperty(obj, "getInternalExpoRouterParams", { get: function getInternalExpoRouterParams() {

  return closure_10;

}, set: undefined });
  Object.defineProperty(obj, "hasParam", { get: function hasParam() {

  return closure_11;

}, set: undefined });
  Object.defineProperty(obj, "removeInternalExpoRouterParams", { get: function removeInternalExpoRouterParams() {

  return closure_13;

}, set: undefined });
  Object.defineProperty(obj, "removeParams", { get: function removeParams() {

  return closure_12;

}, set: undefined });
  Object.defineProperty(obj, "warnIfNestedParams", { get: function warnIfNestedParams() {

  return closure_8;

}, set: undefined });
  Object.defineProperty(obj, "warnIfScreenParam", { get: function warnIfScreenParam() {

  return closure_7;

}, set: undefined });
  for (const key10044 in obj) {
    let tmp4 = key10044;
    let _Object = Object;
    let obj1 = { enumerable: true, get: null };
    let _Object2 = Object;
    obj1.get = Object.getOwnPropertyDescriptor(obj, key10044).get;
    let definePropertyResult1 = defineProperty(exports, key10044, obj1);
    continue;
  }
  closure_0 = "__internal_expo_router_no_animation";
  closure_1 = "__internal__expo_router_is_preview_navigation";
  closure_2 = "__internal_expo_router_zoom_transition_source_id";
  closure_3 = "__internal_expo_router_zoom_transition_screen_id";
  closure_4 = "__internal_expo_router_preview_id";
  closure_5 = "internal_gestureEnabled";
  const items = [, , , , ];
  items[0] = "__internal_expo_router_no_animation";
  items[1] = "__internal__expo_router_is_preview_navigation";
  items[2] = "__internal_expo_router_zoom_transition_source_id";
  items[3] = "__internal_expo_router_zoom_transition_screen_id";
  items[4] = "__internal_expo_router_preview_id";
  closure_6 = items;
  const weakSet = new WeakSet();
  const weakSet1 = new WeakSet();
}
