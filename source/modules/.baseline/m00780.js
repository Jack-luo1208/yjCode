module.exports = function f782(global, require, importDefault, importAll, module, exports, dependencyMap) {
  const obj = { enumerable: true, get() { /* body not rendered: F5770 */ } };
  Object.defineProperty(exports, "default", obj);
  const obj1 = { enumerable: true, get() { /* body not rendered: F5771 */ } };
  Object.defineProperty(exports, "__INTERNAL_VIEW_CONFIG", obj1);
  const _module = require(300);
  const _module1 = require(59);
  const obj6 = { uiViewClassName: "RNSScreenStack", directEventTypes: { topFinishTransitioning: { registrationName: "onFinishTransitioning" } }, validAttributes: null };
  const obj7 = { nativeContainerBackgroundColor: null };
  const ConditionallyIgnoredEventHandlers = require(110).ConditionallyIgnoredEventHandlers;
  obj7.nativeContainerBackgroundColor = require(67).colorAttribute;
  HermesBuiltin.arraySpread(obj7, ConditionallyIgnoredEventHandlers({ onFinishTransitioning: true }));
  obj6.validAttributes = obj7;
  closure_0 = obj6;
  closure_1 = _module1.get("RNSScreenStack", () => { /* body not rendered: F5772 */ });
}
