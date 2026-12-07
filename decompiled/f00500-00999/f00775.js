function f775(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  const obj = { enumerable: true, get() { /* body not rendered: F5744 */ } };
  Object.defineProperty(exports, "default", obj);
  const obj1 = { enumerable: true, get() { /* body not rendered: F5745 */ } };
  Object.defineProperty(exports, "__INTERNAL_VIEW_CONFIG", obj1);
  const obj7 = { enumerable: true, get() { /* body not rendered: F5746 */ } };
  Object.defineProperty(exports, "Commands", obj7);
  const _module = require(dependencyMap[0]);
  const _module1 = require(dependencyMap[1]);
  const ConditionallyIgnoredEventHandlers = require(dependencyMap[2]).ConditionallyIgnoredEventHandlers;
  closure_0 = require(dependencyMap[3]).dispatchCommand;
  const obj8 = { uiViewClassName: "RNSSearchBar", directEventTypes: { topSearchFocus: { registrationName: "onSearchFocus" }, topSearchBlur: { registrationName: "onSearchBlur" }, topSearchButtonPress: { registrationName: "onSearchButtonPress" }, topCancelButtonPress: { registrationName: "onCancelButtonPress" }, topChangeText: { registrationName: "onChangeText" }, topClose: { registrationName: "onClose" }, topOpen: { registrationName: "onOpen" } }, validAttributes: null };
  const obj9 = { hideWhenScrolling: true, autoCapitalize: true, placeholder: true, placement: true, allowToolbarIntegration: true, obscureBackground: true, hideNavigationBar: true, cancelButtonText: true, barTintColor: require(dependencyMap[4]).colorAttribute, tintColor: require(dependencyMap[4]).colorAttribute, textColor: require(dependencyMap[4]).colorAttribute, autoFocus: true, disableBackButtonOverride: true, inputType: true, hintTextColor: require(dependencyMap[4]).colorAttribute, headerIconColor: require(dependencyMap[4]).colorAttribute, shouldShowHintSearchIcon: true };
  HermesBuiltin.arraySpread(obj9, ConditionallyIgnoredEventHandlers({ onSearchFocus: true, onSearchBlur: true, onSearchButtonPress: true, onCancelButtonPress: true, onChangeText: true, onClose: true, onOpen: true }));
  obj8.validAttributes = obj9;
  closure_1 = obj8;
  closure_2 = _module1.get("RNSSearchBar", function() { /* body not rendered: F5747 */ });
  closure_3 = { blur() { /* body not rendered: F5748 */ }, focus() { /* body not rendered: F5749 */ }, clearText() { /* body not rendered: F5750 */ }, toggleCancelButton() { /* body not rendered: F5751 */ }, setText() { /* body not rendered: F5752 */ }, cancelSearch() { /* body not rendered: F5753 */ } };
}
