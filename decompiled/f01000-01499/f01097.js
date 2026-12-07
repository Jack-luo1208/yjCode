function f1097(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  const obj = { enumerable: true, get() { /* body not rendered: F7203 */ } };
  Object.defineProperty(exports, "default", obj);
  const obj1 = { enumerable: true, get() { /* body not rendered: F7204 */ } };
  Object.defineProperty(exports, "__INTERNAL_VIEW_CONFIG", obj1);
  const _module = require(dependencyMap[0]);
  const _module1 = require(dependencyMap[1]);
  const obj6 = { uiViewClassName: "RNSStackScreen", directEventTypes: { topWillAppear: { registrationName: "onWillAppear" }, topDidAppear: { registrationName: "onDidAppear" }, topWillDisappear: { registrationName: "onWillDisappear" }, topDidDisappear: { registrationName: "onDidDisappear" }, topDismiss: { registrationName: "onDismiss" }, topNativeDismissPrevented: { registrationName: "onNativeDismissPrevented" } }, validAttributes: null };
  const obj7 = { activityMode: true, screenKey: true, preventNativeDismiss: true };
  HermesBuiltin.arraySpread(obj7, require(dependencyMap[2]).ConditionallyIgnoredEventHandlers({ onWillAppear: true, onDidAppear: true, onWillDisappear: true, onDidDisappear: true, onDismiss: true, onNativeDismissPrevented: true }));
  obj6.validAttributes = obj7;
  closure_0 = obj6;
  closure_1 = _module1.get("RNSStackScreen", function() { /* body not rendered: F7205 */ });
}
