module.exports = function f60(global, require, importDefault, importAll, module, exports, dependencyMap) {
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
  const obj10 = { enumerable: true, get() {

  return closure_1;

} };
  Object.defineProperty(exports, "__INTERNAL_VIEW_CONFIG", obj10);
  const _module = require(59);
  closure_129_0 = _module;
  closure_129_1 = undefined;
  if (!_module) {
    const obj11 = {};
    closure_129_1 = obj11;
    if (_module) {
      const _Object = Object;
      const keys = Object.keys(_module);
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
      obj.get = function get() { /* body not rendered: F10194 */ };
      ownPropertyDescriptor = obj;
    }
    defineProperty(tmp4, arg0, ownPropertyDescriptor);
  }

});
    }
    obj11.default = _module;
    obj4 = obj11;
  } else {
    obj4 = _module;
  }
  const _module1 = require(111);
  if (!_module1) {
    const obj12 = { default: null };
    obj12.default = _module1;
    obj6 = obj12;
  } else {
    obj6 = _module1;
  }
  const _module2 = require(67);
  closure_0 = obj6.default({ supportedCommands: ["focus", "blur", "setTextAndSelection"] });
  const obj13 = { uiViewClassName: "AndroidTextInput", bubblingEventTypes: null, directEventTypes: { topScroll: { registrationName: "onScroll" } }, validAttributes: { acceptDragAndDropTypes: true, maxFontSizeMultiplier: true, adjustsFontSizeToFit: true, minimumFontScale: true, autoFocus: true, placeholder: true, inlineImagePadding: true, contextMenuHidden: true, textShadowColor: _module2.colorAttribute, maxLength: true, selectTextOnFocus: true, textShadowRadius: true, underlineColorAndroid: _module2.colorAttribute, textDecorationLine: true, submitBehavior: true, textAlignVertical: true, fontStyle: true, textShadowOffset: true, selectionColor: _module2.colorAttribute, selectionHandleColor: _module2.colorAttribute, placeholderTextColor: _module2.colorAttribute, importantForAutofill: true, lineHeight: true, textTransform: true, returnKeyType: true, keyboardType: true, multiline: true, color: _module2.colorAttribute, autoComplete: true, numberOfLines: true, letterSpacing: true, returnKeyLabel: true, fontSize: true, onKeyPress: true, cursorColor: _module2.colorAttribute, text: true, showSoftInputOnFocus: true, textAlign: true, autoCapitalize: true, autoCorrect: true, caretHidden: true, secureTextEntry: true, textBreakStrategy: true, onScroll: true, onContentSizeChange: true, disableFullscreenUI: true, includeFontPadding: true, fontWeight: true, fontFamily: true, fontVariationSettings: _module2.fontVariationSettingsAttribute, allowFontScaling: true, onSelectionChange: true, mostRecentEventCount: true, inlineImageLeft: true, editable: true, fontVariant: true, borderBottomRightRadius: true, borderBottomColor: _module2.colorAttribute, borderRadius: true, borderRightColor: _module2.colorAttribute, borderColor: _module2.colorAttribute, borderTopRightRadius: true, borderStyle: true, borderBottomLeftRadius: true, borderLeftColor: _module2.colorAttribute, borderTopLeftRadius: true, borderTopColor: _module2.colorAttribute } };
  const obj14 = { topEndEditing: { phasedRegistrationNames: { bubbled: "onEndEditing", captured: "onEndEditingCapture" } }, topKeyPress: { phasedRegistrationNames: { bubbled: "onKeyPress", captured: "onKeyPressCapture" } }, topSubmitEditing: { phasedRegistrationNames: { bubbled: "onSubmitEditing", captured: "onSubmitEditingCapture" } } };
  obj13.bubblingEventTypes = obj14;
  closure_1 = obj13;
  closure_2 = obj4.get("AndroidTextInput", function() {

  return closure_1;

});
}
