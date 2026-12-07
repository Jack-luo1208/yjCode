module.exports = function f391(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let obj4;
  let obj6;
  const obj = { enumerable: true, get() {

  return closure_2;

} };
  Object.defineProperty(exports, "default", obj);
  const obj1 = { enumerable: true, get() {

  return closure_0;

} };
  Object.defineProperty(exports, "Commands", obj1);
  const obj9 = { enumerable: true, get() {

  return closure_1;

} };
  Object.defineProperty(exports, "__INTERNAL_VIEW_CONFIG", obj9);
  const _module = require(67);
  const _module1 = require(59);
  closure_129_0 = _module1;
  closure_129_1 = undefined;
  if (!_module1) {
    const obj10 = {};
    closure_129_1 = obj10;
    if (_module1) {
      const _Object = Object;
      const keys = Object.keys(_module1);
      const item = keys.forEach(function() {
  var arg0;

  closure_0 = arg0;
  if (arg0 < "default") {
    const _Object = Object;
    let ownPropertyDescriptor = Object.getOwnPropertyDescriptor(closure_0, arg0);
    const _Object2 = Object;
    const tmp4 = closure_1;
    if (!ownPropertyDescriptor.get) {
      const obj = { enumerable: true, get: null };
      obj.get = function get() { /* body not rendered: F10380 */ };
      ownPropertyDescriptor = obj;
    }
    defineProperty(tmp4, arg0, ownPropertyDescriptor);
  }

});
    }
    obj10.default = _module1;
    obj4 = obj10;
  } else {
    obj4 = _module1;
  }
  const _module2 = require(110);
  const _module3 = require(111);
  if (!_module3) {
    const obj11 = { default: null };
    obj11.default = _module3;
    obj6 = obj11;
  } else {
    obj6 = _module3;
  }
  const _module4 = require(47);
  closure_0 = obj6.default({ supportedCommands: ["setIsVisible_EXPERIMENTAL"] });
  closure_1 = { uiViewClassName: "RCTImageView", bubblingEventTypes: {}, directEventTypes: { topLoadStart: { registrationName: "onLoadStart" }, topProgress: { registrationName: "onProgress" }, topError: { registrationName: "onError" }, topLoad: { registrationName: "onLoad" }, topLoadEnd: { registrationName: "onLoadEnd" } }, validAttributes: { blurRadius: true, defaultSource: true, internal_analyticTag: true, resizeMethod: true, resizeMode: true, resizeMultiplier: true, tintColor: _module.colorAttribute, borderBottomLeftRadius: true, borderTopLeftRadius: true, src: true, source: true, borderRadius: true, headers: true, shouldNotifyLoadEvents: true, overlayColor: _module.colorAttribute, borderColor: _module.colorAttribute, accessible: true, progressiveRenderingEnabled: true, fadeDuration: true, borderBottomRightRadius: true, borderTopRightRadius: true, loadingIndicatorSrc: true } };
  const obj12 = { uiViewClassName: "RCTImageView", bubblingEventTypes: {}, directEventTypes: { topLoadStart: { registrationName: "onLoadStart" }, topProgress: { registrationName: "onProgress" }, topError: { registrationName: "onError" }, topLoad: { registrationName: "onLoad" }, topLoadEnd: { registrationName: "onLoadEnd" } }, validAttributes: { blurRadius: true, defaultSource: true, internal_analyticTag: true, resizeMethod: true, resizeMode: true, resizeMultiplier: true, tintColor: _module.colorAttribute, borderBottomLeftRadius: true, borderTopLeftRadius: true, src: true, source: true, borderRadius: true, headers: true, shouldNotifyLoadEvents: true, overlayColor: _module.colorAttribute, borderColor: _module.colorAttribute, accessible: true, progressiveRenderingEnabled: true, fadeDuration: true, borderBottomRightRadius: true, borderTopRightRadius: true, loadingIndicatorSrc: true } };
  closure_2 = obj4.get("RCTImageView", function() {

  return closure_1;

});
}
