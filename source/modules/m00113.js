module.exports = function f115(global, require, importDefault, importAll, module, exports, dependencyMap) {
  const obj = { enumerable: true, get() {

  return closure_0;

} };
  Object.defineProperty(exports, "default", obj);
  const _module = require(110);
  const _module1 = require(67);
  const obj1 = { bubblingEventTypes: null, directEventTypes: { topScroll: { registrationName: "onScroll" }, topSelectionChange: { registrationName: "onSelectionChange" }, topContentSizeChange: { registrationName: "onContentSizeChange" }, topChangeSync: { registrationName: "onChangeSync" }, topKeyPressSync: { registrationName: "onKeyPressSync" } }, validAttributes: null };
  const obj7 = { topBlur: { phasedRegistrationNames: { bubbled: "onBlur", captured: "onBlurCapture" } }, topChange: { phasedRegistrationNames: { bubbled: "onChange", captured: "onChangeCapture" } }, topEndEditing: { phasedRegistrationNames: { bubbled: "onEndEditing", captured: "onEndEditingCapture" } }, topFocus: { phasedRegistrationNames: { bubbled: "onFocus", captured: "onFocusCapture" } }, topKeyPress: { phasedRegistrationNames: { bubbled: "onKeyPress", captured: "onKeyPressCapture" } }, topSubmitEditing: { phasedRegistrationNames: { bubbled: "onSubmitEditing", captured: "onSubmitEditingCapture" } }, topTouchCancel: { phasedRegistrationNames: { bubbled: "onTouchCancel", captured: "onTouchCancelCapture" } }, topTouchEnd: { phasedRegistrationNames: { bubbled: "onTouchEnd", captured: "onTouchEndCapture" } }, topTouchMove: { phasedRegistrationNames: { bubbled: "onTouchMove", captured: "onTouchMoveCapture" } } };
  obj1.bubblingEventTypes = obj7;
  const obj8 = { acceptDragAndDropTypes: true, dynamicTypeRamp: true, fontSize: true, fontWeight: true, fontVariant: true, textShadowOffset: null, allowFontScaling: true, fontStyle: true, fontVariationSettings: null, textTransform: true, textAlign: true, fontFamily: true, lineHeight: true, isHighlighted: true, writingDirection: true, textDecorationLine: true, textShadowRadius: true, letterSpacing: true, textDecorationStyle: true, textDecorationColor: null, color: null, maxFontSizeMultiplier: true, textShadowColor: null, editable: true, inputAccessoryViewID: true, inputAccessoryViewButtonLabel: true, caretHidden: true, enablesReturnKeyAutomatically: true, placeholderTextColor: null, clearButtonMode: true, keyboardType: true, selection: true, returnKeyType: true, submitBehavior: true, mostRecentEventCount: true, scrollEnabled: true, selectionColor: null, contextMenuHidden: true, secureTextEntry: true, placeholder: true, autoCorrect: true, multiline: true, numberOfLines: true, textContentType: true, maxLength: true, autoCapitalize: true, keyboardAppearance: true, passwordRules: true, spellCheck: true, selectTextOnFocus: true, text: true, clearTextOnFocus: true, showSoftInputOnFocus: true, autoFocus: true, lineBreakStrategyIOS: true, lineBreakModeIOS: true, smartInsertDelete: true };
  obj8.textShadowOffset = { diff: require(78).default };
  ({ fontVariationSettingsAttribute: obj5.fontVariationSettings, colorAttribute: obj5.textDecorationColor, colorAttribute: obj5.color, colorAttribute: obj5.textShadowColor, colorAttribute: obj5.placeholderTextColor, colorAttribute: obj5.selectionColor } = _module1);
  const obj9 = { diff: require(78).default };
  HermesBuiltin.arraySpread(obj8, _module.ConditionallyIgnoredEventHandlers({ onChange: true, onSelectionChange: true, onContentSizeChange: true, onScroll: true, onChangeSync: true, onKeyPressSync: true }));
  obj8.disableKeyboardShortcuts = true;
  obj1.validAttributes = obj8;
  closure_0 = obj1;
}
