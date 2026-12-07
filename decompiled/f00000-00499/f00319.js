function f319(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  let defaultResult1;
  let obj6;
  let tmp6;
  const obj = { enumerable: true, get() { /* body not rendered: F3451 */ } };
  Object.defineProperty(exports, "NativeText", obj);
  const obj1 = { enumerable: true, get() { /* body not rendered: F3452 */ } };
  Object.defineProperty(exports, "NativeVirtualText", obj1);
  const obj9 = { enumerable: true, get() { /* body not rendered: F3453 */ } };
  Object.defineProperty(exports, "NativeSelectableText", obj9);
  const _module = require(dependencyMap[0]);
  closure_0 = require(dependencyMap[1]);
  const _module1 = require(dependencyMap[2]);
  if (!_module1) {
    const obj10 = { default: null };
    obj10.default = _module1;
    tmp6 = obj10;
  } else {
    tmp6 = _module1;
  }
  const _module2 = require(dependencyMap[3]);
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
  let defaultResult = obj6.default("RCTText", function() { /* body not rendered: F3454 */ });
  closure_3 = defaultResult;
  if (global.RN$Bridgeless) {
    defaultResult1 = obj6.default("RCTVirtualText", function() { /* body not rendered: F3455 */ });
  } else {
    defaultResult1 = defaultResult;
    const _default = tmp6.default;
  }
  closure_4 = defaultResult1;
  if (_module.enablePreparedTextLayout()) {
    defaultResult = obj6.default("RCTSelectableText", () => { /* body not rendered: F3456 */ });
  }
  closure_5 = defaultResult;
}
