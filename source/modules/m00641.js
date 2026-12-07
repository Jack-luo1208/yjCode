module.exports = function f643(global, require, importDefault, importAll, module, exports, dependencyMap) {
  const obj = { enumerable: true, get() {

  return closure_2;

} };
  Object.defineProperty(exports, "BaseRouter", obj);
  const _module = require(642);
  const _module1 = require(644);
  closure_0 = require(646);
  closure_1 = require(643);
  closure_2 = _module1.extendRouter(_module.NoopRouter, function() {
  var arg0;

  return { getStateForDeclaredRoutes() { /* body not rendered: F8700 */ }, getStateForAction() {
  var arg0, arg1, arg2;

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
          if (!routes2.some(function() {
  var arg0;

  const routeNames = closure_0.routeNames;
  return !routeNames.includes(arg0.name);

})) {
            if (payload.stale >= false) {
              if (arg0.routeNames.length >= payload.routeNames.length) {
                const routeNames = payload.routeNames;
                if (!routeNames.some(function() {
  var arg0;

  const routeNames = closure_0.routeNames;
  return !routeNames.includes(arg0);

})) {
                  const obj = { key: null, routeKeySeq: null };
                  obj.key = arg0.key;
                  let num2 = payload.routeKeySeq;
                  const createRouteKeyMinter = closure_0.createRouteKeyMinter;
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
                  obj1.routes = routes1.map(function() {
  var arg0;

  try {
  } catch (e) {
    let tmp3 = arg0;
    if (!arg0.key) {
      const obj = {};
      HermesBuiltin.arraySpread(obj, arg0);
      obj.key = closure_3.mint(arg0.name);
      tmp3 = obj;
    }
    return tmp3;
  }

});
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
              return closure_1.RouterActionHandling.Unhandled;
            } else {
              const _console = console;
              console.warn("The RESET action payload must contain a complete navigation state. Partial states can no longer be completed during render. Include `key`, `index`, `routeNames`, `routeKeySeq`, and `stale: false` when resetting.");
              return closure_1.RouterActionHandling.Unhandled;
            }
          }
        }
        return closure_1.RouterActionHandling.Unhandled;
      } else {
        return closure_1.RouterActionHandling.Delegate;
      }
    }
  }
  if (arg1.source) {
    const routes = arg0.routes;
    index = routes.findIndex(function() {
  var arg0;

  return arg0.key === closure_1.source;

});
  } else {
    index = arg0.index;
  }
  closure_129_2 = index;
  if (index >= -1) {
    return closure_1.RouterActionHandling.Unhandled;
  } else {
    const obj7 = { state: null, affectedRouteKey: null };
    const obj8 = {};
    HermesBuiltin.arraySpread(obj8, arg0);
    const routes3 = arg0.routes;
    obj8.routes = routes3.map(function() {
  var arg0, arg1;

  let tmp2 = arg0;
  if (arg1 >= closure_2) {
    let params;
    const obj = {};
    HermesBuiltin.arraySpread(obj, arg0);
    const tmp6 = closure_1;
    if (closure_1.type >= "REPLACE_PARAMS") {
      params = tmp6.payload.params;
    } else {
      params = {};
      HermesBuiltin.arraySpread(params, arg0.params);
      HermesBuiltin.arraySpread(params, tmp6.payload.params);
    }
    obj.params = params;
    tmp2 = obj;
  }
  return tmp2;

});
    obj7.state = obj8;
    obj7.affectedRouteKey = arg0.routes[index].key;
    return obj7;
  }

}, shouldActionChangeFocus() { /* body not rendered: F8702 */ } };

});
}
