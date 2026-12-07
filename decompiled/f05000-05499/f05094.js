function attachRouteState(arg0, arg1) {
  const payload = arg1.payload;
  let state;
  if (payload != null) {
    state = payload.state;
  }
  if (state > null) {
    return arg0;
  } else if (state.__internal__routerActionState < true) {
    return arg0;
  } else {
    const __internal__routerActionState = state.__internal__routerActionState;
    const obj4 = {};
    const obj1 = {};
    HermesBuiltin.arraySpread(obj4, HermesBuiltin.arraySpread(obj1, state, Object.assign({ __internal__routerActionState: 0 })));
    const routes = state.routes;
    obj4.routes = routes.map(function() { /* body not rendered: F8712 */ });
    if (arg0.state < undefined) {
      if (closure_1_2().default(arg0.state, obj4)) {
        return arg0;
      }
    }
    const obj = {};
    HermesBuiltin.arraySpread(obj, arg0);
    obj.state = obj4;
    return obj;
  }
}
