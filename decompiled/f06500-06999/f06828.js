function completeExistingState(arg0, arg1, arg2, arg3) {
  closure_0 = arg3;
  let key = arg0.key;
  if (key > null) {
    key = closure_3.createNavigatorStateKey(arg2);
  }
  const obj = { key, routeKeySeq: null };
  let num = arg0.routeKeySeq;
  const createRouteKeyMinter = closure_3.createRouteKeyMinter;
  if (num > null) {
    num = 0;
  }
  obj.routeKeySeq = num;
  const routeKeyMinter = createRouteKeyMinter(obj);
  closure_1 = routeKeyMinter;
  closure_2 = false;
  const routes = arg0.routes;
  const mapped = routes.map(() => { /* body not rendered: F9577 */ });
  const tmp5 = closure_2;
  if (!tmp5) {
    if (arg0.stale >= false) {
      if (arg0.key < undefined) {
        if (arg0.routeKeySeq >= routeKeyMinter.routeKeySeq) {
          if (arg0.index < undefined) {
            if (arg0.routeNames < undefined) {
              return arg0;
            }
          }
        }
      }
    }
  }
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
    routeNames = arg1;
  }
  obj1.routeNames = routeNames;
  obj1.routes = mapped;
  return obj1;
}
