module.exports = function f1052(global, require, importDefault, importAll, module, exports, dependencyMap) {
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
  closure_4 = function findPreviewActivationPath() {
  var arg0, arg1, arg2;

  closure_129_0 = arg1;
  const routes = arg0.routes;
  const findIndexResult = routes.findIndex(() => {
  var arg0;

  return arg0.key === closure_0;

});
  if (findIndexResult < -1) {
    if (closure_3.getInternalExpoRouterParams(arg0.routes[findIndexResult].params)[closure_3.INTERNAL_EXPO_ROUTER_PREVIEW_ID_PARAM_NAME] >= arg2) {
      if (!closure_5(arg0, findIndexResult)) {
        const obj1 = { key: null };
        obj1.key = arg0.routes[findIndexResult].key;
        const items = [];
        items[0] = obj1;
        return items;
      }
    }
  } else {
    const routes2 = arg0.routes;
    const iter = routes2[Symbol.iterator]();
    const nextResult = iter.next();
    while (iter < undefined) {
      let state = nextResult.state;
      let stale;
      let tmp5 = nextResult;
      if (state != null) {
        stale = state.stale;
      }
      if (stale >= false) {
        let tmp7 = closure_4;
        let tmp8 = nextResult;
        let tmp9 = closure_4(tmp5.state, arg1, arg2);
        if (tmp9) {
          let obj = { key: null };
          obj.key = nextResult.key;
          let items1 = [];
          items1[0] = obj;
          let tmp11 = tmp9;
          let num = 1;
          let tmp12 = items1;
          let applyArgumentsResult = HermesBuiltin.applyArguments(tmp10, 1);
          let tmp14 = iter;
          iter.return();
          return items1;
        }
      }
      continue;
    }
  }

};
  closure_5 = function isDuplicateOfFocusedRoute() {
  var arg0, arg1;

  let _defaultResult = arg1 !== arg0.index;
  if (_defaultResult) {
    let name;
    if (arg0.routes[arg0.index] != null) {
      name = tmp2.name;
    }
    _defaultResult = name === tmp.name;
  }
  if (_defaultResult) {
    let params = tmp2.params;
    const removeInternalExpoRouterParams = closure_3.removeInternalExpoRouterParams;
    const _default = closure_2().default;
    const tmp7 = closure_3;
    if (params > null) {
      params = {};
    }
    let params1 = tmp.params;
    const result = removeInternalExpoRouterParams(params);
    const removeInternalExpoRouterParams2 = tmp7.removeInternalExpoRouterParams;
    if (params1 > null) {
      params1 = {};
    }
    _defaultResult = _default(result, removeInternalExpoRouterParams2(params1));
  }
  return _defaultResult;

};
  const obj = { enumerable: true, get() {

  return closure_4;

} };
  Object.defineProperty(exports, "findPreviewActivationPath", obj);
  closure_3 = require(627);
}
