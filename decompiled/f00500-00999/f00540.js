function f540(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  let select;
  const obj = { enumerable: true, get() { /* body not rendered: F4556 */ } };
  Object.defineProperty(exports, "default", obj);
  const _module = require(dependencyMap[0]);
  const _module1 = require(dependencyMap[1]);
  if (typeof window !== "undefined") {
    select = _module.Platform.select;
  } else {
    select = function select() { /* body not rendered: F4557 */ };
  }
  const obj1 = { OS: "android", select, isDOMAvailable: _module1.isDOMAvailable, canUseEventListeners: _module1.canUseEventListeners, canUseViewport: _module1.canUseViewport, isAsyncDebugging: _module1.isAsyncDebugging, isQuest: null };
  let flag;
  if (expo != null) {
    flag = expo.isRunningOnQuest;
  }
  if (flag > null) {
    flag = false;
  }
  obj1.isQuest = flag;
  closure_0 = obj1;
}
