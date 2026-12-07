module.exports = function f775(global, require, importDefault, importAll, module, exports, dependencyMap) {
  const obj = { enumerable: true, get() {

  return closure_2;

} };
  Object.defineProperty(exports, "default", obj);
  const obj1 = { enumerable: true, get() {

  return closure_1;

} };
  Object.defineProperty(exports, "__INTERNAL_VIEW_CONFIG", obj1);
  const obj7 = { enumerable: true, get() {

  return closure_3;

} };
  Object.defineProperty(exports, "Commands", obj7);
  const _module = require(300);
  const _module1 = require(59);
  const ConditionallyIgnoredEventHandlers = require(110).ConditionallyIgnoredEventHandlers;
  closure_0 = require(38).dispatchCommand;
  const obj8 = { uiViewClassName: "RNSSearchBar", directEventTypes: { topSearchFocus: { registrationName: "onSearchFocus" }, topSearchBlur: { registrationName: "onSearchBlur" }, topSearchButtonPress: { registrationName: "onSearchButtonPress" }, topCancelButtonPress: { registrationName: "onCancelButtonPress" }, topChangeText: { registrationName: "onChangeText" }, topClose: { registrationName: "onClose" }, topOpen: { registrationName: "onOpen" } }, validAttributes: null };
  const obj9 = { hideWhenScrolling: true, autoCapitalize: true, placeholder: true, placement: true, allowToolbarIntegration: true, obscureBackground: true, hideNavigationBar: true, cancelButtonText: true, barTintColor: require(67).colorAttribute, tintColor: require(67).colorAttribute, textColor: require(67).colorAttribute, autoFocus: true, disableBackButtonOverride: true, inputType: true, hintTextColor: require(67).colorAttribute, headerIconColor: require(67).colorAttribute, shouldShowHintSearchIcon: true };
  HermesBuiltin.arraySpread(obj9, ConditionallyIgnoredEventHandlers({ onSearchFocus: true, onSearchBlur: true, onSearchButtonPress: true, onCancelButtonPress: true, onChangeText: true, onClose: true, onOpen: true }));
  obj8.validAttributes = obj9;
  closure_1 = obj8;
  closure_2 = _module1.get("RNSSearchBar", function() {

  return closure_1;

});
  closure_3 = { blur() {
  var arg0;

  closure_0(arg0, "blur", []);

}, focus() {
  var arg0;

  closure_0(arg0, "focus", []);

}, clearText() {
  var arg0;

  closure_0(arg0, "clearText", []);

}, toggleCancelButton() {
  var arg0, arg1;

  const items = [];
  items[0] = arg1;
  closure_0(arg0, "toggleCancelButton", items);

}, setText() {
  var arg0, arg1;

  const items = [];
  items[0] = arg1;
  closure_0(arg0, "setText", items);

}, cancelSearch() {
  var arg0;

  let items;
  let tmp;
  try {
    items = [];
    tmp = closure_0;
  } catch (e) {
    tmp(arg0, "cancelSearch", items);
  }

} };
}
