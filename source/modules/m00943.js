module.exports = function f945(global, require, importDefault, importAll, module, exports, dependencyMap) {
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
  closure_3 = function useStandardActions() {
  var arg0, arg1;

  closure_129_0 = arg0;
  closure_129_1 = arg1;
  const items = [, ];
  items[0] = arg0;
  items[1] = arg1;
  return closure_2().useMemo(() => {

  return { back() {

  const obj = { type: "GO_BACK", target: closure_1 };
  closure_0.dispatch(obj);

}, navigate() {
  var arg0, arg1;

  let dispatch;
  try {
    dispatch = closure_0.dispatch;
  } catch (e) {
    const action = { type: "NAVIGATE", payload: null, target: null };
    const obj1 = { name: null, params: null };
    obj1.name = arg0;
    obj1.params = arg1;
    action.payload = obj1;
    action.target = closure_1;
    dispatch(action);
  }

} };

}, items);

};
  const obj = { enumerable: true, get() {

  return closure_3;

} };
  Object.defineProperty(exports, "useStandardActions", obj);
}
