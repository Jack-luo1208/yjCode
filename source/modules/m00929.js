module.exports = function f931(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = require;
  closure_1 = dependencyMap;
  closure_2 = function _react() {

  let first;
  let tmp;
  try {
    first = closure_1[0];
    tmp = closure_0;
  } catch (e) {
    const tmpResult = tmp(first);
    closure_129_0 = tmpResult;
    closure_2 = function _react() {

  return closure_0;

};
    return tmpResult;
  }

};
  closure_10 = function useReconcileTabHistory() {
  var arg0;

  let state;
  if (arg0 != null) {
    state = arg0.state;
  }
  if (state > null) {
    state = closure_2().use(closure_9.NavigatorStateContext);
  }
  closure_0 = state;
  let navigation;
  if (arg0 != null) {
    navigation = arg0.navigation;
  }
  if (navigation > null) {
    navigation = closure_2().use(closure_5.NavigationHelpersContext);
  }
  closure_1 = navigation;
  const useResult = closure_2().use(closure_6.RootNavigationStateContext);
  if (state) {
    if (navigation) {
      let findStateByKeyResult = useResult;
      if (findStateByKeyResult) {
        findStateByKeyResult = closure_3.findStateByKey(useResult, state.key);
      }
      closure_2 = findStateByKeyResult;
      const items = [, , ];
      items[0] = findStateByKeyResult;
      items[1] = navigation;
      items[2] = state;
      const clientLayoutEffect = closure_8.useClientLayoutEffect(() => { /* body not rendered: F9354 */ }, items);
    }
  }
  const error = new Error("Could not reconcile the tab history because `unstable_useReconcileTabHistory` found no navigator. Call it inside the content of a tab navigator, or pass the navigator `state` and `navigation`.");
  throw error;

};
  const obj = { enumerable: true, get() {

  return closure_10;

} };
  Object.defineProperty(exports, "useReconcileTabHistory", obj);
  closure_3 = require(714);
  closure_4 = require(930);
  closure_5 = require(675);
  closure_6 = require(718);
  closure_7 = require(652);
  closure_8 = require(632);
  closure_9 = require(734);
}
