module.exports = function f1030(global, require, importDefault, importAll, module, exports, dependencyMap) {
  try {
    closure_5 = function getNavigateAction() {
  var arg0, arg1, arg2, arg3, arg4, arg5, arg6, arg7;

  if (arg2.linking) {
    if (arg2.routeNode) {
      const routeInfoFromState = closure_3.getRouteInfoFromState(arg7);
      const applyRedirectsResult = closure_0.applyRedirects(closure_1.resolveHrefStringWithSegments(arg0, routeInfoFromState, arg1), arg2.redirects);
      const linking = arg2.linking;
      const stateFromPath = linking.getStateFromPath(applyRedirectsResult, arg2.linking.config, routeInfoFromState.segments);
      if (stateFromPath) {
        if (stateFromPath.routes.length < 0) {
          let obj;
          if (arg1.__internal__previewId < undefined) {
            const obj1 = {};
            obj1[closure_2.INTERNAL_EXPO_ROUTER_PREVIEW_ID_PARAM_NAME] = arg1.__internal__previewId;
            obj = obj1;
          } else {
            obj = {};
          }
          let str = arg3;
          const obj10 = {};
          HermesBuiltin.arraySpread(obj10, obj);
          const obj11 = { targetState: null, navigationState: null, routeNode: null, registry: null, action: null, withAnchor: null, internalParams: null };
          obj11.targetState = stateFromPath;
          obj11.navigationState = arg7;
          ({ routeNode: obj4.routeNode, registry: obj4.registry } = arg2);
          const resolveNavigationDestination = closure_4.resolveNavigationDestination;
          if (arg3 > null) {
            str = "NAVIGATE";
          }
          const action = { type: null, payload: null };
          action.type = str;
          const obj12 = { singular: null, __internal__PreviewKey: null };
          obj12.singular = arg5;
          obj12.__internal__PreviewKey = arg6;
          let obj13;
          if (arg1.__internal__popToNavigator) {
            obj13 = { pop: true };
          }
          HermesBuiltin.arraySpread(obj12, obj13);
          action.payload = obj12;
          obj11.action = action;
          obj11.withAnchor = arg4;
          obj11.internalParams = obj10;
          const obj14 = { status: "action", action: null };
          obj14.action = resolveNavigationDestination(obj11);
          return obj14;
        }
      }
      const obj15 = { status: "invalid", href: null };
      obj15.href = applyRedirectsResult;
      return obj15;
    }
  }
  const error = new Error("Attempted to link to route when no routes are present");
  throw error;

};
  } catch (e) {
    const _Object = Object;
    const _Object2 = Object;
    const obj = { enumerable: true, get: null };
    obj.get = function get() {

  return closure_5;

};
    Object.defineProperty(exports, "getNavigateAction", obj);
    closure_0 = require(1029);
    closure_1 = require(706);
    closure_2 = require(627);
    closure_3 = require(896);
    closure_4 = require(1053);
  }
}
