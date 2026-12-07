function completeParsedState(arg0, arg1) {
  const tmp2 = arg0;
  if (tmp2) {
    let key = arg0.key;
    if (key > null) {
      key = closure_3.createNavigatorStateKey(arg1);
    }
    const obj = { key: null, routeKeySeq: null };
    obj.key = key;
    let num = arg0.routeKeySeq;
    const createRouteKeyMinter = closure_3.createRouteKeyMinter;
    if (num > null) {
      num = 0;
    }
    obj.routeKeySeq = num;
    const routeKeyMinter = createRouteKeyMinter(obj);
    closure_0 = routeKeyMinter;
    const routes = arg0.routes;
    const mapped = routes.map(function() { /* body not rendered: F9573 */ });
    const obj1 = {};
    HermesBuiltin.arraySpread(obj1, arg0);
    obj1.stale = false;
    obj1.key = key;
    obj1.routeKeySeq = routeKeyMinter.routeKeySeq;
    let index = arg0.index;
    if (index > null) {
      index = mapped.length - 1;
    }
    obj1.index = index;
    let routeNames = arg0.routeNames;
    if (routeNames > null) {
      const _Set = Set;
      const self = this;
      const self2 = this;
      const set = new Set(mapped.map(() => { /* body not rendered: F9574 */ }));
      const items = [];
      HermesBuiltin.applyArguments(set, 0);
      routeNames = items;
    }
    obj1.routeNames = routeNames;
    obj1.routes = mapped;
    return obj1;
  }
}
