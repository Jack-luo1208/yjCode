function f427(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  const obj = { enumerable: true, get() { /* body not rendered: F4175 */ } };
  Object.defineProperty(exports, "default", obj);
  const obj1 = { enumerable: true, get() { /* body not rendered: F4176 */ } };
  Object.defineProperty(exports, "__INTERNAL_VIEW_CONFIG", obj1);
  const obj7 = { enumerable: true, get() { /* body not rendered: F4177 */ } };
  Object.defineProperty(exports, "Commands", obj7);
  const _module = require(dependencyMap[0]);
  const _module1 = require(dependencyMap[1]);
  const _module2 = require(dependencyMap[2]);
  const _module3 = require(dependencyMap[3]);
  const ConditionallyIgnoredEventHandlers = require(dependencyMap[4]).ConditionallyIgnoredEventHandlers;
  closure_0 = require(dependencyMap[5]).dispatchCommand;
  const obj8 = { uiViewClassName: "AndroidDrawerLayout", directEventTypes: { topDrawerSlide: { registrationName: "onDrawerSlide" }, topDrawerStateChanged: { registrationName: "onDrawerStateChanged" }, topDrawerOpen: { registrationName: "onDrawerOpen" }, topDrawerClose: { registrationName: "onDrawerClose" } }, validAttributes: null };
  const obj9 = { keyboardDismissMode: true, drawerBackgroundColor: require(dependencyMap[6]).colorAttribute, drawerPosition: true, drawerWidth: true, drawerLockMode: true, statusBarBackgroundColor: require(dependencyMap[6]).colorAttribute };
  HermesBuiltin.arraySpread(obj9, ConditionallyIgnoredEventHandlers({ onDrawerSlide: true, onDrawerStateChanged: true, onDrawerOpen: true, onDrawerClose: true }));
  obj8.validAttributes = obj9;
  closure_1 = obj8;
  closure_2 = _module3.get("AndroidDrawerLayout", () => { /* body not rendered: F4178 */ });
  closure_3 = { openDrawer() { /* body not rendered: F4179 */ }, closeDrawer() { /* body not rendered: F4180 */ } };
}
