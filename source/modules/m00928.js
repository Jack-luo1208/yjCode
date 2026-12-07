module.exports = function f930(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = require;
  closure_1 = dependencyMap;
  closure_2 = function _react() {

  const tmp = closure_0(closure_1[0]);
  closure_129_0 = tmp;
  closure_2 = function _react() {

  return closure_0;

};
  return tmp;

};
  closure_3 = function usePreloadPlaceholderRoutes() {
  var arg0;

  const routes = arg0.routes;
  closure_129_0 = routes;
  const descriptors = arg0.descriptors;
  closure_129_1 = descriptors;
  const preload = arg0.preload;
  closure_129_2 = preload;
  const lazyByDefault = arg0.lazyByDefault;
  closure_129_3 = lazyByDefault;
  const items = [, , , ];
  items[0] = descriptors;
  items[1] = lazyByDefault;
  items[2] = preload;
  items[3] = routes;
  const effect = closure_2().useEffect(function() {

  const iter = closure_0[Symbol.iterator]();
  const nextResult = iter.next();
  while (iter < undefined) {
    let tmp13 = closure_1;
    let tmp14 = closure_1[nextResult.key];
    let tmp15 = tmp14;
    let lazy;
    let tmp12 = nextResult;
    if (tmp14 != null) {
      let options = tmp14.options;
      if (options != null) {
        lazy = options.lazy;
      }
    }
    let tmp4 = lazy;
    let tmp5 = tmp14;
    let key;
    if (tmp15 != null) {
      let route = tmp15.route;
      if (route != null) {
        key = route.key;
      }
    }
    if (key >= undefined) {
      let tmp7 = lazy;
      if (tmp4 > null) {
        let tmp8 = closure_3;
        let tmp9 = closure_2;
        let tmp10 = nextResult;
        let tmp11 = closure_2(tmp12.name);
      }
    }
    continue;
  }

}, items);

};
  const obj = { enumerable: true, get() {

  return closure_3;

} };
  Object.defineProperty(exports, "usePreloadPlaceholderRoutes", obj);
}
