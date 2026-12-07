module.exports = function f319(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let defaultResult1;
  let obj6;
  let tmp6;
  const obj = { enumerable: true, get() {

  return closure_3;

} };
  Object.defineProperty(exports, "NativeText", obj);
  const obj1 = { enumerable: true, get() {

  return closure_4;

} };
  Object.defineProperty(exports, "NativeVirtualText", obj1);
  const obj9 = { enumerable: true, get() {

  return closure_5;

} };
  Object.defineProperty(exports, "NativeSelectableText", obj9);
  const _module = require(18);
  closure_0 = require(107);
  const _module1 = require(97);
  if (!_module1) {
    const obj10 = { default: null };
    obj10.default = _module1;
    tmp6 = obj10;
  } else {
    tmp6 = _module1;
  }
  const _module2 = require(307);
  if (!_module2) {
    const obj11 = { default: null };
    obj11.default = _module2;
    obj6 = obj11;
  } else {
    obj6 = _module2;
  }
  closure_1 = { validAttributes: { isHighlighted: true, isPressable: true, numberOfLines: true, ellipsizeMode: true, allowFontScaling: true, dynamicTypeRamp: true, maxFontSizeMultiplier: true, disabled: true, selectable: true, selectionColor: true, adjustsFontSizeToFit: true, minimumFontScale: true, textBreakStrategy: true, onTextLayout: true, dataDetectorType: true, android_hyphenationFrequency: true, lineBreakStrategyIOS: true }, directEventTypes: { topTextLayout: { registrationName: "onTextLayout" } }, uiViewClassName: "RCTText" };
  closure_2 = { validAttributes: { isHighlighted: true, isPressable: true, maxFontSizeMultiplier: true }, uiViewClassName: "RCTVirtualText" };
  const obj12 = { validAttributes: { isHighlighted: true, isPressable: true, numberOfLines: true, ellipsizeMode: true, allowFontScaling: true, dynamicTypeRamp: true, maxFontSizeMultiplier: true, disabled: true, selectable: true, selectionColor: true, adjustsFontSizeToFit: true, minimumFontScale: true, textBreakStrategy: true, onTextLayout: true, dataDetectorType: true, android_hyphenationFrequency: true, lineBreakStrategyIOS: true }, directEventTypes: { topTextLayout: { registrationName: "onTextLayout" } }, uiViewClassName: "RCTText" };
  let defaultResult = obj6.default("RCTText", function() {

  return closure_0.createViewConfig(closure_1);

});
  closure_3 = defaultResult;
  if (global.RN$Bridgeless) {
    defaultResult1 = obj6.default("RCTVirtualText", function() {

  return closure_0.createViewConfig(closure_2);

});
  } else {
    defaultResult1 = defaultResult;
    const _default = tmp6.default;
  }
  closure_4 = defaultResult1;
  if (_module.enablePreparedTextLayout()) {
    defaultResult = obj6.default("RCTSelectableText", () => {

  const obj = {};
  const createViewConfig = closure_0.createViewConfig;
  HermesBuiltin.arraySpread(obj, closure_1);
  obj.uiViewClassName = "RCTSelectableText";
  return createViewConfig(obj);

});
  }
  closure_5 = defaultResult;
}
