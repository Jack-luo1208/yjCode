function f1112(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  const obj = { enumerable: true, get() { /* body not rendered: F7239 */ } };
  Object.defineProperty(exports, "default", obj);
  const obj1 = { enumerable: true, get() { /* body not rendered: F7240 */ } };
  Object.defineProperty(exports, "__INTERNAL_VIEW_CONFIG", obj1);
  const _module = require(dependencyMap[0]);
  const _module1 = require(dependencyMap[1]);
  const obj6 = { uiViewClassName: "RNSFormSheetHost", directEventTypes: { topWillAppear: { registrationName: "onWillAppear" }, topDidAppear: { registrationName: "onDidAppear" }, topWillDisappear: { registrationName: "onWillDisappear" }, topDidDisappear: { registrationName: "onDidDisappear" }, topDismiss: { registrationName: "onDismiss" }, topNativeDismiss: { registrationName: "onNativeDismiss" }, topNativeDismissPrevented: { registrationName: "onNativeDismissPrevented" }, topDetentChanged: { registrationName: "onDetentChanged" }, topSyncFlush: { registrationName: "onSyncFlush" } }, validAttributes: null };
  const obj7 = { isOpen: true, detents: true, prefersGrabberVisible: true, preferredCornerRadius: true, largestUndimmedDetentIndex: true, initialDetentIndex: true, prefersScrollingExpandsWhenScrolledToEdge: true, preventNativeDismiss: true, nativeContainerBackgroundColor: null };
  const ConditionallyIgnoredEventHandlers = require(dependencyMap[2]).ConditionallyIgnoredEventHandlers;
  obj7.nativeContainerBackgroundColor = require(dependencyMap[3]).colorAttribute;
  HermesBuiltin.arraySpread(obj7, ConditionallyIgnoredEventHandlers({ onWillAppear: true, onDidAppear: true, onWillDisappear: true, onDidDisappear: true, onDismiss: true, onNativeDismiss: true, onNativeDismissPrevented: true, onDetentChanged: true, onSyncFlush: true }));
  obj6.validAttributes = obj7;
  closure_0 = obj6;
  closure_1 = _module1.get("RNSFormSheetHost", () => { /* body not rendered: F7241 */ });
}
