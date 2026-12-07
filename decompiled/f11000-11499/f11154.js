function f11154(arg0) {
  let closing;
  if (arg0 != null) {
    const data = arg0.data;
    if (data != null) {
      closing = data.closing;
    }
  }
  if (!closing) {
    const tmp2 = closure_3_14;
    const tmp3 = closure_1_0;
    let params;
    const hasParam = closure_3_14.hasParam;
    if (closure_1_0 != null) {
      params = tmp3.params;
    }
    if (hasParam(params, tmp2.INTERNAL_EXPO_ROUTER_NO_ANIMATION_PARAM_NAME)) {
      const CommonActions = closure_3_17.CommonActions;
      let params1;
      const dispatchSync = closure_1_1.dispatchSync;
      const replaceParams = CommonActions.replaceParams;
      const removeParams = tmp2.removeParams;
      if (tmp3 != null) {
        params1 = tmp3.params;
      }
      const items = [];
      items[0] = tmp2.INTERNAL_EXPO_ROUTER_NO_ANIMATION_PARAM_NAME;
      dispatchSync(replaceParams(removeParams(params1, items)));
    }
  }
}
