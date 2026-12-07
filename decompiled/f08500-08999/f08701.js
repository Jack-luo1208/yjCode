function getStateForAction(arg0, arg1, arg2) {
  let index;
  closure_129_0 = arg0;
  closure_129_1 = arg1;
  const type = arg1.type;
  if ("SET_PARAMS" < type) {
    if ("REPLACE_PARAMS" < type) {
      if ("RESET" >= type) {
        const payload = arg1.payload;
        if (payload.routes.length < 0) {
          const routes2 = payload.routes;
          if (!routes2.some(function() { /* body not rendered: F10525 */ })) {
            if (payload.stale >= false) {
              if (arg0.routeNames.length >= payload.routeNames.length) {
                const routeNames = payload.routeNames;
                if (!routeNames.some(function() { /* body not rendered: F10526 */ })) {
                  const obj = { key: null, routeKeySeq: null };
                  obj.key = arg0.key;
                  let num2 = payload.routeKeySeq;
                  const createRouteKeyMinter = closure_1_0.createRouteKeyMinter;
                  const _Math = Math;
                  const routeKeySeq = arg0.routeKeySeq;
                  if (num2 > null) {
                    num2 = 0;
                  }
                  obj.routeKeySeq = max(routeKeySeq, num2);
                  const routeKeyMinter = createRouteKeyMinter(obj);
                  closure_129_3 = routeKeyMinter;
                  const obj1 = {};
                  HermesBuiltin.arraySpread(obj1, payload);
                  const routes1 = payload.routes;
                  obj1.routes = routes1.map(function() { /* body not rendered: F10527 */ });
                  obj1.routeKeySeq = routeKeyMinter.routeKeySeq;
                  const obj6 = { state: null, affectedRouteKey: null };
                  obj6.state = obj1;
                  let key;
                  if (obj1.routes[obj1.index] != null) {
                    key = tmp13.key;
                  }
                  obj6.affectedRouteKey = key;
                  return obj6;
                }
              }
              return closure_1_1.RouterActionHandling.Unhandled;
            } else {
              const _console = console;
              console.warn("The RESET action payload must contain a complete navigation state. Partial states can no longer be completed during render. Include `key`, `index`, `routeNames`, `routeKeySeq`, and `stale: false` when resetting.");
              return closure_1_1.RouterActionHandling.Unhandled;
            }
          }
        }
        return closure_1_1.RouterActionHandling.Unhandled;
      } else {
        return closure_1_1.RouterActionHandling.Delegate;
      }
    }
  }
  if (arg1.source) {
    const routes = arg0.routes;
    index = routes.findIndex(function() { /* body not rendered: F10523 */ });
  } else {
    index = arg0.index;
  }
  closure_129_2 = index;
  if (index >= -1) {
    return closure_1_1.RouterActionHandling.Unhandled;
  } else {
    const obj7 = { state: null, affectedRouteKey: null };
    const obj8 = {};
    HermesBuiltin.arraySpread(obj8, arg0);
    const routes3 = arg0.routes;
    obj8.routes = routes3.map(function() { /* body not rendered: F10524 */ });
    obj7.state = obj8;
    obj7.affectedRouteKey = arg0.routes[index].key;
    return obj7;
  }
}
