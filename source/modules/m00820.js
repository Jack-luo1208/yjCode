module.exports = function f822(global, require, importDefault, importAll, module, exports, dependencyMap) {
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
  closure_5 = function useRouterActions() {

  const enqueueRoutingIntent = closure_4.useEnqueueRoutingIntent();
  closure_0 = enqueueRoutingIntent;
  const setRoutingTransitionMode = closure_4.useSetRoutingTransitionMode();
  closure_1 = setRoutingTransitionMode;
  const items = [, ];
  items[0] = enqueueRoutingIntent;
  items[1] = setRoutingTransitionMode;
  return closure_2().useMemo(() => { /* body not rendered: F9061 */ }, items);

};
  const obj = { enumerable: true, get() {

  return closure_5;

} };
  Object.defineProperty(exports, "useRouterActions", obj);
  closure_3 = require(690);
  closure_4 = require(689);
}
