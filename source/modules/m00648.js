module.exports = function f650(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = require;
  closure_1 = dependencyMap;
  closure_2 = function _reactfastcompare() {

  let tmp2;
  const tmp = closure_0(closure_1[0]);
  if (!tmp) {
    const obj = { default: null };
    obj.default = tmp;
    tmp2 = obj;
  } else {
    tmp2 = tmp;
  }
  closure_129_0 = tmp2;
  closure_2 = function _reactfastcompare() {

  return closure_0;

};
  return tmp2;

};
  closure_3 = function attachRouteState() {
  var arg0, arg1;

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
    obj4.routes = routes.map(function() {
  var arg0;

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

});
    if (arg0.state < undefined) {
      if (closure_2().default(arg0.state, obj4)) {
        return arg0;
      }
    }
    const obj = {};
    HermesBuiltin.arraySpread(obj, arg0);
    obj.state = obj4;
    return obj;
  }

};
  const obj = { enumerable: true, get() {

  return closure_3;

} };
  Object.defineProperty(exports, "attachRouteState", obj);
}
