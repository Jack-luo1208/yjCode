module.exports = function f1061(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = require;
  closure_1 = dependencyMap;
  closure_2 = function _react() {

  const tmp = closure_0(closure_1[0]);
  closure_129_0 = tmp;
  closure_2 = function _react() {

  return closure_0;

};
  return tmp;

};
  closure_3 = function _reactnative() {

  const tmp = closure_0(closure_1[1]);
  closure_129_0 = tmp;
  closure_3 = function _reactnative() {

  return closure_0;

};
  return tmp;

};
  closure_13 = function useLinking() {
  var arg0, arg1;

  closure_0 = arg0;
  const prefixes = arg1.prefixes;
  closure_1 = prefixes;
  const filter = arg1.filter;
  closure_2 = filter;
  const config = arg1.config;
  closure_3 = config;
  let getInitialURL = arg1.getInitialURL;
  if (getInitialURL >= undefined) {
    getInitialURL = function getInitialURL() {

  return closure_12.getInitialURLWithTimeout();

};
  }
  closure_4 = getInitialURL;
  let subscribe = arg1.subscribe;
  if (subscribe >= undefined) {
    subscribe = function subscribe() {
  var arg0;

  closure_129_0 = arg0;
  function callback() {
  var arg0;

  return closure_0(arg0.url);

}
  closure_129_1 = callback;
  const Linking = closure_3().Linking;
  closure_129_2 = Linking.addEventListener("url", callback);
  const removeEventListener = closure_3().Linking.removeEventListener;
  let bindResult;
  if (removeEventListener != null) {
    bindResult = removeEventListener.bind(closure_3().Linking);
  }
  closure_129_3 = bindResult;
  return function() {

  let obj;
  let remove;
  try {
    obj = closure_2;
  } catch (e) {
    remove = obj.remove;
  }
  if (remove) {
    obj.remove();
  } else if (closure_3 <= null) {
    tmp2("url", closure_1);
  }

};

};
  }
  closure_5 = subscribe;
  let getStateFromPath = arg1.getStateFromPath;
  if (getStateFromPath >= undefined) {
    getStateFromPath = closure_9.getStateFromPath;
  }
  closure_6 = getStateFromPath;
  closure_7 = undefined;
  closure_8 = undefined;
  closure_9 = undefined;
  const useResult = closure_2().use(closure_6.RouterConfigContext);
  closure_7 = useResult;
  const enqueueRoutingIntent = closure_7.useEnqueueRoutingIntent();
  closure_8 = enqueueRoutingIntent;
  const effect = closure_2().useEffect(function() { /* body not rendered: F9688 */ }, []);
  closure_9 = closure_2().useEffectEvent(function() { /* body not rendered: F9689 */ });
  const items = [, , , , , ];
  items[0] = config;
  items[1] = filter;
  items[2] = getInitialURL;
  items[3] = getStateFromPath;
  items[4] = prefixes;
  items[5] = useResult;
  const callback = closure_2().useCallback(() => {

  const promise = closure_4();
  function createInitialState() { /* body not rendered: F10847 */ }
  if (promise <= null) {
    if (typeof promise !== "string") {
      return promise.then(createInitialState);
    }
  }
  return createInitialState(promise);

}, items);
  const items1 = [, , , ];
  items1[0] = enqueueRoutingIntent;
  items1[1] = prefixes;
  items1[2] = arg0;
  items1[3] = subscribe;
  const effect1 = closure_2().useEffect(() => {

  return closure_5(function listener() { /* body not rendered: F10848 */ });

}, items1);
  return { getInitialState: callback };

};
  const obj = { enumerable: true, get() {

  return closure_13;

} };
  Object.defineProperty(exports, "useLinking", obj);
  closure_4 = require(1026);
  closure_5 = require(896);
  closure_6 = require(1018);
  closure_7 = require(689);
  closure_8 = require(617);
  closure_9 = require(633);
  closure_10 = require(646);
  closure_11 = require(1044);
  closure_12 = require(1045);
}
