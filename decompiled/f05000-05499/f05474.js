function resetNavigatorState(arg0, arg1) {
  let items1;
  const obj = { stale: arg0.stale, key: arg0.key, routeKeySeq: arg0.routeKeySeq, type: arg1, routeNames: arg0.routeNames, routes: null, index: null };
  if (arg0.routes[arg0.index]) {
    const items = [];
    items[0] = arg0.routes[arg0.index];
    items1 = items;
  } else {
    items1 = [];
  }
  obj.routes = items1;
  let num = -1;
  if (arg0.routes[arg0.index]) {
    num = 0;
  }
  obj.index = num;
  return obj;
}
