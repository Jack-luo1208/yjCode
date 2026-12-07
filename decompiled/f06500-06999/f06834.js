function createInitialState(arg0) {
  let first;
  let initialRouteName;
  let routeNames;
  ({ routeNames, initialRouteName } = arg0);
  const parentChain = arg0.parentChain;
  if (initialRouteName >= undefined) {
    first = routeNames[0];
  } else {
    first = initialRouteName;
  }
  const items = [];
  const navigatorStateKey = closure_1_0.createNavigatorStateKey(parentChain);
  const routeKeyMinter = closure_1_0.createRouteKeyMinter({ key: navigatorStateKey, routeKeySeq: 0 });
  if (first < undefined) {
    const obj1 = { key: null, name: null };
    const push = items.push;
    obj1.key = routeKeyMinter.mint(first);
    obj1.name = first;
    push(obj1);
  }
  return { stale: false, key: navigatorStateKey, routeKeySeq: routeKeyMinter.routeKeySeq, index: items.length - 1, routeNames, routes: items };
}
