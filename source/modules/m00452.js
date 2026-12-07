module.exports = function f454(global, require, importDefault, importAll, module, exports, dependencyMap) {
  const obj = { enumerable: true, get() {

  return closure_2;

} };
  Object.defineProperty(exports, "default", obj);
  const obj1 = { enumerable: true, get() {

  return closure_1;

} };
  Object.defineProperty(exports, "__INTERNAL_VIEW_CONFIG", obj1);
  const obj7 = { enumerable: true, get() {

  return closure_3;

} };
  Object.defineProperty(exports, "Commands", obj7);
  const _module = require(111);
  const _module1 = require(305);
  const _module2 = require(50);
  const _module3 = require(59);
  const ConditionallyIgnoredEventHandlers = require(110).ConditionallyIgnoredEventHandlers;
  closure_0 = require(38).dispatchCommand;
  const obj8 = { uiViewClassName: "PullToRefreshView", directEventTypes: { topRefresh: { registrationName: "onRefresh" } }, validAttributes: null };
  const obj9 = { tintColor: require(67).colorAttribute, titleColor: require(67).colorAttribute, title: true, progressViewOffset: true, refreshing: true };
  HermesBuiltin.arraySpread(obj9, ConditionallyIgnoredEventHandlers({ onRefresh: true }));
  obj8.validAttributes = obj9;
  closure_1 = obj8;
  closure_2 = _module3.get("PullToRefreshView", () => {

  return closure_1;

});
  closure_3 = { setNativeRefreshing() {
  var arg0, arg1;

  const items = [];
  items[0] = arg1;
  closure_0(arg0, "setNativeRefreshing", items);

} };
}
