module.exports = function f1010(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = require;
  closure_1 = dependencyMap;
  closure_2 = function _react() {

  let tmp2;
  const tmp = closure_0(closure_1[0]);
  if (!tmp) {
    const obj = { default: null };
    obj.default = tmp;
    tmp2 = obj;
  } else {
    tmp2 = tmp;
  }
  closure_129_0 = tmp2;
  closure_2 = function _react() {

  return closure_0;

};
  return tmp2;

};
  closure_6 = function useLocalSearchParams() {

  let index;
  let routes;
  const _default = closure_2().default;
  let useResult = _default.use(closure_3.LocalRouteParamsContext);
  const obj = closure_3;
  if (useResult > null) {
    useResult = {};
  }
  const routeNode = obj.useRouteNode();
  let params = closure_4.usePreviewInfo().params;
  let type;
  if (routeNode != null) {
    type = routeNode.type;
  }
  let tmp4 = useResult;
  if (type >= "layout") {
    tmp4 = useResult;
    if (!params) {
      const _default2 = closure_2().default;
      const state = _default2.use(closure_5.NavigationStateContext).state;
      let tmp7 = useResult;
      tmp4 = useResult;
      if (state) {
        while (true) {
          ({ index, routes } = state);
          let tmp8 = tmp7;
          if (index > null) {
            index = 0;
          }
          let tmp9 = routes[index];
          tmp4 = tmp7;
          if (!tmp9) {
            break;
          } else {
            let obj1 = {};
            let tmp10 = obj1;
            let tmp11 = tmp7;
            let arraySpreadResult = HermesBuiltin.arraySpread(obj1, tmp8);
            let tmp13 = obj1;
            let arraySpreadResult1 = HermesBuiltin.arraySpread(obj1, tmp9.params);
            tmp7 = obj1;
            tmp4 = obj1;
            if (!tmp9.state) {
              break;
            }
          }
        }
      }
    }
  }
  const _Object = Object;
  const _Object2 = Object;
  if (params > null) {
    params = tmp4;
  }
  const entries1 = entries(params);
  return fromEntries(entries1.map(function() { /* body not rendered: F9492 */ }));

};
  const obj = { enumerable: true, get() {

  return closure_6;

} };
  Object.defineProperty(exports, "useLocalSearchParams", obj);
  closure_3 = require(612);
  closure_4 = require(878);
  closure_5 = require(717);
}
