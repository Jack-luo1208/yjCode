module.exports = function f444(global, require, importDefault, importAll, module, exports, dependencyMap) {
  const obj = { enumerable: true, get() { /* body not rendered: F4239 */ } };
  Object.defineProperty(exports, "default", obj);
  const obj1 = { enumerable: true, get() { /* body not rendered: F4240 */ } };
  Object.defineProperty(exports, "__INTERNAL_VIEW_CONFIG", obj1);
  const _module = require(305);
  const _module1 = require(59);
  const obj6 = { uiViewClassName: "ModalHostView", directEventTypes: { topRequestClose: { registrationName: "onRequestClose" }, topShow: { registrationName: "onShow" }, topDismiss: { registrationName: "onDismiss" }, topOrientationChange: { registrationName: "onOrientationChange" } }, validAttributes: null };
  const obj7 = { animationType: true, presentationStyle: true, transparent: true, statusBarTranslucent: true, navigationBarTranslucent: true, hardwareAccelerated: true, visible: true, allowSwipeDismissal: true, supportedOrientations: true, identifier: true };
  HermesBuiltin.arraySpread(obj7, require(110).ConditionallyIgnoredEventHandlers({ onRequestClose: true, onShow: true, onDismiss: true, onOrientationChange: true }));
  obj6.validAttributes = obj7;
  closure_0 = obj6;
  closure_1 = _module1.get("ModalHostView", () => { /* body not rendered: F4241 */ });
}
