function f876(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  const obj = { enumerable: true, get() { /* body not rendered: F6103 */ } };
  Object.defineProperty(arg5, "internalNavigationEvents", obj);
  const obj1 = { actionDispatched: null, routePreloaded: null };
  obj1.actionDispatched = new Set();
  const set = new Set();
  obj1.routePreloaded = new Set();
  closure_0 = obj1;
  closure_1 = { addListener() { /* body not rendered: F6104 */ }, emit() { /* body not rendered: F6105 */ } };
  const set1 = new Set();
}
