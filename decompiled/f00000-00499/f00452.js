function f452(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  const obj = { enumerable: true, get() { /* body not rendered: F4261 */ } };
  Object.defineProperty(exports, "default", obj);
  const obj1 = { enumerable: true, get() { /* body not rendered: F4262 */ } };
  Object.defineProperty(exports, "__INTERNAL_VIEW_CONFIG", obj1);
  const obj7 = { enumerable: true, get() { /* body not rendered: F4263 */ } };
  Object.defineProperty(exports, "Commands", obj7);
  const _module = require(dependencyMap[0]);
  const _module1 = require(dependencyMap[1]);
  const _module2 = require(dependencyMap[2]);
  const _module3 = require(dependencyMap[3]);
  const ConditionallyIgnoredEventHandlers = require(dependencyMap[4]).ConditionallyIgnoredEventHandlers;
  closure_0 = require(dependencyMap[5]).dispatchCommand;
  const obj8 = { uiViewClassName: "AndroidSwipeRefreshLayout", directEventTypes: { topRefresh: { registrationName: "onRefresh" } }, validAttributes: null };
  const _module4 = require(dependencyMap[6]);
  let _default = _module4;
  if ("default" in _module4) {
    _default = _module4.default;
  }
  const obj9 = { enabled: true, colors: { process: _default }, progressBackgroundColor: require(dependencyMap[7]).colorAttribute, size: true, progressViewOffset: true, refreshing: true };
  HermesBuiltin.arraySpread(obj9, ConditionallyIgnoredEventHandlers({ onRefresh: true }));
  obj8.validAttributes = obj9;
  closure_1 = obj8;
  closure_2 = _module3.get("AndroidSwipeRefreshLayout", () => { /* body not rendered: F4264 */ });
  closure_3 = { setNativeRefreshing() { /* body not rendered: F4265 */ } };
}
