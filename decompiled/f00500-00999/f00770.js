function f770(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  const obj = { enumerable: true, get() { /* body not rendered: F5731 */ } };
  Object.defineProperty(exports, "default", obj);
  const obj1 = { enumerable: true, get() { /* body not rendered: F5732 */ } };
  Object.defineProperty(exports, "__INTERNAL_VIEW_CONFIG", obj1);
  const _module = require(dependencyMap[0]);
  const _module1 = require(dependencyMap[1]);
  const obj6 = { uiViewClassName: "RNSScreenStackHeaderConfig", directEventTypes: { topAttached: { registrationName: "onAttached" }, topDetached: { registrationName: "onDetached" }, topPressHeaderBarButtonItem: { registrationName: "onPressHeaderBarButtonItem" }, topPressHeaderBarButtonMenuItem: { registrationName: "onPressHeaderBarButtonMenuItem" } }, validAttributes: null };
  const obj7 = { backgroundColor: null, backTitle: true, backTitleFontFamily: true, backTitleFontSize: true, backTitleVisible: true, color: null, direction: true, hidden: true, hideShadow: true, largeTitle: true, largeTitleFontFamily: true, largeTitleFontSize: true, largeTitleFontWeight: true, largeTitleBackgroundColor: null, largeTitleHideShadow: true, largeTitleColor: null, translucent: true, title: true, titleFontFamily: true, titleFontSize: true, titleFontWeight: true, titleColor: null, disableBackButtonMenu: true, backButtonDisplayMode: true, hideBackButton: true, backButtonInCustomView: true, blurEffect: true, topInsetEnabled: true, headerLeftBarButtonItems: true, headerRightBarButtonItems: true, synchronousShadowStateUpdatesEnabled: true, userInterfaceStyle: true, consumeTopInset: true, consumeLeftInset: true, consumeRightInset: true, consumeBottomInset: true, legacyTopInsetBehavior: true };
  const ConditionallyIgnoredEventHandlers = require(dependencyMap[2]).ConditionallyIgnoredEventHandlers;
  obj7.backgroundColor = require(dependencyMap[3]).colorAttribute;
  obj7.color = require(dependencyMap[3]).colorAttribute;
  obj7.largeTitleBackgroundColor = require(dependencyMap[3]).colorAttribute;
  obj7.largeTitleColor = require(dependencyMap[3]).colorAttribute;
  obj7.titleColor = require(dependencyMap[3]).colorAttribute;
  HermesBuiltin.arraySpread(obj7, ConditionallyIgnoredEventHandlers({ onAttached: true, onDetached: true, onPressHeaderBarButtonItem: true, onPressHeaderBarButtonMenuItem: true }));
  obj6.validAttributes = obj7;
  closure_0 = obj6;
  closure_1 = _module1.get("RNSScreenStackHeaderConfig", () => { /* body not rendered: F5733 */ });
}
