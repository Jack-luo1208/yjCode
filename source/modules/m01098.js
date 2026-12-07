module.exports = function f1100(global, require, importDefault, importAll, module, exports, dependencyMap) {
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
  const obj8 = { uiViewClassName: "RNSStackHeaderConfigAndroid", directEventTypes: { topToolbarMenuItemPress: { registrationName: "onToolbarMenuItemPress" }, topToolbarMenuGroupSelectionChange: { registrationName: "onToolbarMenuGroupSelectionChange" } }, validAttributes: null };
  const obj9 = { title: true, hidden: true, transparent: true, backButtonHidden: true, type: true, backButtonTintColorNormal: require(67).colorAttribute, backButtonTintColorPressed: require(67).colorAttribute, backButtonTintColorFocused: require(67).colorAttribute, backButtonDrawableIconResourceName: true, backButtonImageIconResource: null, scrollFlagScroll: true, scrollFlagEnterAlways: true, scrollFlagEnterAlwaysCollapsed: true, scrollFlagExitUntilCollapsed: true, scrollFlagSnap: true, toolbarMenu: true, toolbarMenuGroupDividerEnabled: true };
  const _module2 = require(79);
  let _default = _module2;
  if ("default" in _module2) {
    _default = _module2.default;
  }
  obj9.backButtonImageIconResource = { process: _default };
  HermesBuiltin.arraySpread(obj9, ConditionallyIgnoredEventHandlers({ onToolbarMenuItemPress: true, onToolbarMenuGroupSelectionChange: true }));
  obj8.validAttributes = obj9;
  closure_1 = obj8;
  closure_2 = _module1.get("RNSStackHeaderConfigAndroid", () => {

  return closure_1;

});
  closure_3 = { updateToolbarMenuElements() {
  var arg0, arg1;

  const items = [];
  items[0] = arg1;
  closure_0(arg0, "updateToolbarMenuElements", items);

} };
}
