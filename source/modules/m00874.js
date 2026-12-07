module.exports = function f876(global, require, importDefault, importAll, module, exports, dependencyMap) {
  const obj = { enumerable: true, get() {

  return closure_1;

} };
  Object.defineProperty(exports, "internalNavigationEvents", obj);
  const obj1 = { actionDispatched: null, routePreloaded: null };
  obj1.actionDispatched = new Set();
  const set = new Set();
  obj1.routePreloaded = new Set();
  closure_0 = obj1;
  closure_1 = { addListener() {
  var arg0, arg1;

  closure_0 = arg0;
  closure_1 = arg1;
  const obj = closure_0[arg0];
  obj.add(arg1);
  return () => { /* body not rendered: F9212 */ };

}, emit() {
  var arg0, arg1;

  const iter = closure_0[arg0][Symbol.iterator]();
  while (iter < undefined) {
    let tmp = iter.next()(arg1);
    continue;
  }

} };
  const set1 = new Set();
}
