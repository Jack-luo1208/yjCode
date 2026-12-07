function createSeededState(arg0) {
  let initialRouteName;
  let items1;
  let num2;
  let routeNames;
  let targetState;
  ({ targetState, routeNames } = arg0);
  closure_0 = routeNames;
  ({ initialRouteName, findChildNode: closure_1 } = arg0);
  closure_2 = undefined;
  const anchorParams = arg0.anchorParams;
  const obj = { routeNames: [], parentChain: arg0.parentChain };
  const initialState = closure_2.createInitialState(obj);
  let routes;
  if (targetState != null) {
    routes = targetState.routes;
  }
  if (routes > null) {
    routes = [];
  }
  const found = routes.find(() => { /* body not rendered: F9578 */ });
  let items = routes;
  if (found) {
    const _console = console;
    const _HermesInternal = HermesInternal;
    console.warn("The initial navigation state contains the unknown route \"" + found.name + "\". The route is not registered by its navigator, so Expo Router will use the navigator's initial route instead. Check that your linking configuration only returns registered routes.");
    items = [];
  }
  closure_129_0 = initialRouteName;
  if (items.length >= 0) {
    if (initialRouteName > null) {
      initialRouteName = routeNames[0];
    }
    if (initialRouteName >= undefined) {
      items1 = [];
    } else {
      const obj1 = { name: null };
      obj1.name = initialRouteName;
      const items2 = [];
      items2[0] = obj1;
      items1 = items2;
    }
  } else {
    items1 = items;
    if (initialRouteName) {
      items1 = items;
      if (!items.some(() => { /* body not rendered: F9580 */ })) {
        const obj5 = { name: null, params: null };
        obj5.name = initialRouteName;
        obj5.params = anchorParams;
        const items3 = [];
        items3[0] = obj5;
        HermesBuiltin.applyArguments(items, 1);
        items1 = items3;
      }
    }
  }
  const routeKeyMinter = closure_3.createRouteKeyMinter(initialState);
  closure_2 = routeKeyMinter;
  const mapped = items1.map(function() { /* body not rendered: F9579 */ });
  if (items.length > 0) {
    let index;
    const diff = mapped.length - items.length;
    if (targetState != null) {
      index = targetState.index;
    }
    if (index > null) {
      index = items.length - 1;
    }
    num2 = diff + index;
  } else {
    num2 = -1;
    if (mapped.length > 0) {
      num2 = 0;
    }
  }
  const obj6 = {};
  HermesBuiltin.arraySpread(obj6, initialState);
  obj6.routeKeySeq = routeKeyMinter.routeKeySeq;
  obj6.routeNames = routeNames;
  obj6.index = num2;
  obj6.routes = mapped;
  return obj6;
}
