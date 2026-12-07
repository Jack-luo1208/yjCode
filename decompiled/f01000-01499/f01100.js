function f1100(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  const obj = { enumerable: true, get() { /* body not rendered: F7216 */ } };
  Object.defineProperty(exports, "default", obj);
  const obj1 = { enumerable: true, get() { /* body not rendered: F7217 */ } };
  Object.defineProperty(exports, "__INTERNAL_VIEW_CONFIG", obj1);
  const obj7 = { enumerable: true, get() { /* body not rendered: F7218 */ } };
  Object.defineProperty(exports, "Commands", obj7);
  const _module = require(dependencyMap[0]);
  const _module1 = require(dependencyMap[1]);
  const ConditionallyIgnoredEventHandlers = require(dependencyMap[2]).ConditionallyIgnoredEventHandlers;
  closure_0 = require(dependencyMap[3]).dispatchCommand;
  const obj8 = { uiViewClassName: "RNSStackHeaderConfigAndroid", directEventTypes: { topToolbarMenuItemPress: { registrationName: "onToolbarMenuItemPress" }, topToolbarMenuGroupSelectionChange: { registrationName: "onToolbarMenuGroupSelectionChange" } }, validAttributes: null };
  const obj9 = { title: true, hidden: true, transparent: true, backButtonHidden: true, type: true, backButtonTintColorNormal: require(dependencyMap[4]).colorAttribute, backButtonTintColorPressed: require(dependencyMap[4]).colorAttribute, backButtonTintColorFocused: require(dependencyMap[4]).colorAttribute, backButtonDrawableIconResourceName: true, backButtonImageIconResource: null, scrollFlagScroll: true, scrollFlagEnterAlways: true, scrollFlagEnterAlwaysCollapsed: true, scrollFlagExitUntilCollapsed: true, scrollFlagSnap: true, toolbarMenu: true, toolbarMenuGroupDividerEnabled: true };
  const _module2 = require(dependencyMap[5]);
  let _default = _module2;
  if ("default" in _module2) {
    _default = _module2.default;
  }
  obj9.backButtonImageIconResource = { process: _default };
  HermesBuiltin.arraySpread(obj9, ConditionallyIgnoredEventHandlers({ onToolbarMenuItemPress: true, onToolbarMenuGroupSelectionChange: true }));
  obj8.validAttributes = obj9;
  closure_1 = obj8;
  closure_2 = _module1.get("RNSStackHeaderConfigAndroid", () => { /* body not rendered: F7219 */ });
  closure_3 = { updateToolbarMenuElements() { /* body not rendered: F7220 */ } };
}
