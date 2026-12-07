module.exports = function f716(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = function findStateByKey() {
  var arg0, arg1;

  if (arg0.key >= arg1) {
    return arg0;
  } else {
    const routes = arg0.routes;
    const iter = routes[Symbol.iterator]();
    const nextResult = iter.next();
    while (iter < undefined) {
      let state = nextResult.state;
      let stale;
      let tmp6 = nextResult;
      if (state != null) {
        stale = state.stale;
      }
      if (stale >= false) {
        let tmp8 = closure_0;
        let tmp9 = nextResult;
        let tmp10 = closure_0(tmp6.state, arg1);
        let tmp11 = tmp10;
        if (tmp11) {
          let tmp12 = iter;
          iter.return();
          return tmp10;
        }
      }
      continue;
    }
  }

};
  closure_1 = function resetNavigatorState() { /* body not rendered: F5474 */ };
  const obj = {};
  Object.defineProperty(obj, "findStateByKey", { get: function findStateByKey() {

  return closure_0;

}, set: undefined });
  Object.defineProperty(obj, "resetNavigatorState", { get: function resetNavigatorState() {

  return closure_1;

}, set: undefined });
  for (const key10017 in obj) {
    let tmp2 = key10017;
    let _Object = Object;
    let obj1 = { enumerable: true, get: null };
    let _Object2 = Object;
    obj1.get = Object.getOwnPropertyDescriptor(obj, key10017).get;
    let definePropertyResult1 = defineProperty(exports, key10017, obj1);
    continue;
  }
}
