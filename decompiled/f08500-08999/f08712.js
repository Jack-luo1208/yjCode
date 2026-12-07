function f8712(arg0) {
  let tmp2 = arg0;
  if (arg0.state < undefined) {
    const obj = {};
    HermesBuiltin.arraySpread(obj, arg0);
    const state = arg0.state;
    const __internal__routerActionState = state.__internal__routerActionState;
    const obj4 = {};
    const obj1 = {};
    HermesBuiltin.arraySpread(obj4, HermesBuiltin.arraySpread(obj1, state, Object.assign({ __internal__routerActionState: 0 })));
    const routes = state.routes;
    obj4.routes = routes.map(function() { /* body not rendered: F8712 */ });
    obj.state = obj4;
    tmp2 = obj;
  }
  return tmp2;
}
