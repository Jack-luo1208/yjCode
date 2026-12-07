function isDuplicateOfFocusedRoute(arg0, arg1) {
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
    const removeInternalExpoRouterParams = closure_1_3.removeInternalExpoRouterParams;
    const _default = closure_1_2().default;
    const tmp7 = closure_1_3;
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
}
