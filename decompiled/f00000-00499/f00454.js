function f454(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  const obj = { enumerable: true, get() { /* body not rendered: F4268 */ } };
  Object.defineProperty(exports, "default", obj);
  const obj1 = { enumerable: true, get() { /* body not rendered: F4269 */ } };
  Object.defineProperty(exports, "__INTERNAL_VIEW_CONFIG", obj1);
  const obj7 = { enumerable: true, get() { /* body not rendered: F4270 */ } };
  Object.defineProperty(exports, "Commands", obj7);
  const _module = require(dependencyMap[0]);
  const _module1 = require(dependencyMap[1]);
  const _module2 = require(dependencyMap[2]);
  const _module3 = require(dependencyMap[3]);
  const ConditionallyIgnoredEventHandlers = require(dependencyMap[4]).ConditionallyIgnoredEventHandlers;
  closure_0 = require(dependencyMap[5]).dispatchCommand;
  const obj8 = { uiViewClassName: "PullToRefreshView", directEventTypes: { topRefresh: { registrationName: "onRefresh" } }, validAttributes: null };
  const obj9 = { tintColor: require(dependencyMap[6]).colorAttribute, titleColor: require(dependencyMap[6]).colorAttribute, title: true, progressViewOffset: true, refreshing: true };
  HermesBuiltin.arraySpread(obj9, ConditionallyIgnoredEventHandlers({ onRefresh: true }));
  obj8.validAttributes = obj9;
  closure_1 = obj8;
  closure_2 = _module3.get("PullToRefreshView", () => { /* body not rendered: F4271 */ });
  closure_3 = { setNativeRefreshing() { /* body not rendered: F4272 */ } };
}
