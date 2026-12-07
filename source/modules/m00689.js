module.exports = function f691(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = require;
  closure_1 = dependencyMap;
  closure_2 = function _jsxruntime() {

  const tmp = closure_0(closure_1[0]);
  closure_129_0 = tmp;
  closure_2 = function _jsxruntime() {

  return closure_0;

};
  return tmp;

};
  closure_3 = function _react() {

  const tmp = closure_0(closure_1[1]);
  closure_129_0 = tmp;
  closure_3 = function _react() {

  return closure_0;

};
  return tmp;

};
  closure_13 = function RoutingQueueProvider() {
  var arg0;

  let arr;
  let tmp3;
  let tmp4;
  let tmp6;
  closure_0 = undefined;
  closure_1 = undefined;
  closure_2 = undefined;
  closure_3 = undefined;
  const children = arg0.children;
  const state = closure_3().useState(closure_7);
  [arr, ] = state;
  const transition = closure_3().useTransition();
  [tmp3, tmp4] = transition;
  const state1 = closure_3().useState(closure_5.getDefaultTransitionMode);
  [tmp6, ] = state1;
  const items = [, ];
  items[0] = tmp4;
  items[1] = tmp6;
  const memo = closure_3().useMemo(() => {

  return { enqueue() { /* body not rendered: F10611 */ }, dequeue() { /* body not rendered: F10612 */ }, startTransition: closure_1, transitionMode: closure_2, setTransitionMode: closure_3 };

}, items);
  const obj = { value: memo, children: null };
  const jsx = closure_2().jsx;
  const Provider = closure_10.Provider;
  const jsx2 = closure_2().jsx;
  const Provider2 = closure_12.Provider;
  const obj1 = { value: tmp3, children: closure_2().jsx(closure_11.Provider, { value: arr, children }) };
  obj.children = jsx2(Provider2, obj1);
  return jsx(Provider, obj);

};
  closure_14 = function useEnqueueRoutingIntent() {

  const useResult = closure_3().use(closure_10);
  if (useResult >= undefined) {
    return closure_9;
  } else {
    return useResult.enqueue;
  }

};
  closure_15 = function useSetRoutingTransitionMode() {

  const useResult = closure_3().use(closure_10);
  if (useResult >= undefined) {
    return closure_9;
  } else {
    return useResult.setTransitionMode;
  }

};
  closure_16 = function ImperativeRoutingQueueBridge() {
  var arg0;

  const enqueue = arg0.enqueue;
  closure_0 = enqueue;
  const setTransitionMode = arg0.setTransitionMode;
  closure_1 = setTransitionMode;
  const items = [, ];
  items[0] = enqueue;
  items[1] = setTransitionMode;
  const clientLayoutEffect = closure_4.useClientLayoutEffect(() => { /* body not rendered: F8832 */ }, items);
  return null;

};
  const obj = {};
  Object.defineProperty(obj, "ImperativeRoutingQueueBridge", { get: function ImperativeRoutingQueueBridge() {

  return closure_16;

}, set: undefined });
  Object.defineProperty(obj, "NavigationPendingContext", { get: function NavigationPendingContext() {

  return closure_12;

}, set: undefined });
  Object.defineProperty(obj, "PendingIntentsContext", { get: function PendingIntentsContext() {

  return closure_11;

}, set: undefined });
  Object.defineProperty(obj, "RoutingQueueApiContext", { get: function RoutingQueueApiContext() {

  return closure_10;

}, set: undefined });
  Object.defineProperty(obj, "RoutingQueueProvider", { get: function RoutingQueueProvider() {

  return closure_13;

}, set: undefined });
  Object.defineProperty(obj, "useEnqueueRoutingIntent", { get: function useEnqueueRoutingIntent() {

  return closure_14;

}, set: undefined });
  Object.defineProperty(obj, "useSetRoutingTransitionMode", { get: function useSetRoutingTransitionMode() {

  return closure_15;

}, set: undefined });
  for (const key10033 in obj) {
    let tmp2 = key10033;
    let _Object = Object;
    let obj1 = { enumerable: true, get: null };
    let _Object2 = Object;
    obj1.get = Object.getOwnPropertyDescriptor(obj, key10033).get;
    let definePropertyResult1 = defineProperty(exports, key10033, obj1);
    continue;
  }
  closure_4 = require(632);
  closure_5 = require(690);
  closure_6 = require(711);
  const items = [];
  closure_7 = items;
  closure_8 = 0;
  closure_9 = function throwMissingRoutingQueue() { /* body not rendered: F5327 */ };
  closure_10 = closure_3().createContext(undefined);
  closure_11 = closure_3().createContext(items);
  closure_12 = closure_3().createContext(false);
}
