function createDestinationState(arg0, arg1, arg2, arg3, arg4) {
  let index = arg0.index;
  const routes = arg0.routes;
  if (index > null) {
    index = arg0.routes.length - 1;
  }
  let name = closure_1_9.getValidInitialRouteName(arg1);
  const items = [];
  HermesBuiltin.applyArguments(arg1.children, 0);
  const sorted = items.sort(closure_1_10.sortRoutesWithInitial(name));
  const mapped = sorted.map(function() { /* body not rendered: F9672 */ });
  const obj = closure_1_9;
  if (routes[index]) {
    if (mapped.includes(routes[index].name)) {
      let key;
      const obj1 = { routeNames: null, initialRouteName: null, parentChain: null };
      obj1.routeNames = mapped;
      const createInitialState = closure_1_6.createInitialState;
      if (!(arg2 && name && name !== routes[index].name)) {
        name = tmp2.name;
      }
      obj1.initialRouteName = name;
      obj1.parentChain = arg4;
      const initialState = createInitialState(obj1);
      const routeKeyMinter = closure_1_7.createRouteKeyMinter(initialState);
      const obj8 = closure_1_7;
      if (arg2 && name && name !== routes[index].name) {
        key = routeKeyMinter.mint(tmp2.name);
      } else {
        key = initialState.routes[0].key;
      }
      const findRouteNodeByNameResult = obj.findRouteNodeByName(arg1, routes[index].name);
      let tmp18;
      if (routes[index].state) {
        if (findRouteNodeByNameResult) {
          const state = tmp2.state;
          tmp18 = closure_1_15(state, findRouteNodeByNameResult, arg2, arg3, obj8.getChainFromRouteKey(key));
        }
      }
      const obj17 = {};
      HermesBuiltin.arraySpread(obj17, initialState.routes[0]);
      obj17.key = key;
      obj17.name = routes[index].name;
      let tmp26;
      if (routes[index].path < undefined) {
        const obj18 = { path: null };
        obj18.path = routes[index].path;
        tmp26 = obj18;
      }
      HermesBuiltin.arraySpread(obj17, tmp26);
      let result = closure_1_5.appendInternalExpoRouterParams(tmp2.params, arg3);
      if (result > null) {
        result = {};
      }
      obj17.params = result;
      let tmp31;
      if (tmp18 < undefined) {
        const obj19 = { state: null };
        obj19.state = tmp18;
        tmp31 = obj19;
      }
      HermesBuiltin.arraySpread(obj17, tmp31);
      const obj20 = {};
      HermesBuiltin.arraySpread(obj20, initialState);
      if (arg2 && name && name !== routes[index].name) {
        obj20.routeKeySeq = routeKeyMinter.routeKeySeq;
        obj20.index = 1;
        const items1 = [, ];
        items1[0] = initialState.routes[0];
        items1[1] = obj17;
        obj20.routes = items1;
        const obj21 = {};
        HermesBuiltin.arraySpread(obj21, obj20);
        obj21.__internal__routerActionState = true;
        return obj21;
      } else {
        const items2 = [];
        items2[0] = obj17;
        obj20.routes = items2;
        const obj22 = {};
        HermesBuiltin.arraySpread(obj22, obj20);
        obj22.__internal__routerActionState = true;
        return obj22;
      }
    } else {
      const _console = console;
      const _HermesInternal = HermesInternal;
      console.warn("The navigation destination contains the unknown route \"" + routes[index].name + "\". The route is not registered by its navigator, so Expo Router will use the navigator's initial route instead. Check that your linking configuration only returns registered routes.");
      const obj23 = { routeNames: null, initialRouteName: null, parentChain: null };
      obj23.routeNames = mapped;
      obj23.initialRouteName = name;
      obj23.parentChain = arg4;
      const obj24 = {};
      HermesBuiltin.arraySpread(obj24, closure_1_6.createInitialState(obj23));
      obj24.__internal__routerActionState = true;
      return obj24;
    }
  } else {
    const obj25 = { routeNames: null, initialRouteName: null, parentChain: null };
    obj25.routeNames = mapped;
    obj25.initialRouteName = name;
    obj25.parentChain = arg4;
    const obj26 = {};
    HermesBuiltin.arraySpread(obj26, closure_1_6.createInitialState(obj25));
    obj26.__internal__routerActionState = true;
    return obj26;
  }
}
