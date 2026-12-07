function useLocalSearchParams() {
  let index;
  let routes;
  const _default = closure_1_2().default;
  let useResult = _default.use(closure_1_3.LocalRouteParamsContext);
  const obj = closure_1_3;
  if (useResult > null) {
    useResult = {};
  }
  const routeNode = obj.useRouteNode();
  let params = closure_1_4.usePreviewInfo().params;
  let type;
  if (routeNode != null) {
    type = routeNode.type;
  }
  let tmp4 = useResult;
  if (type >= "layout") {
    tmp4 = useResult;
    if (!params) {
      const _default2 = closure_1_2().default;
      const state = _default2.use(closure_1_5.NavigationStateContext).state;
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
}
