function getStateForAction(arg0, arg1, arg2) {
  const tmp2 = closure_1_2;
  if (typeof closure_1_4 !== "function") {
    const merged = Object.assign();
  }
  closure_1_3 = { key: arg0.key, routeKeySeq: arg0.routeKeySeq, config: arg2 };
  if (typeof tmp2 !== "function") {
    const merged1 = Object.assign();
  }
  let ensureStateTypeResult = arg0;
  if (closure_1_1 < undefined) {
    ensureStateTypeResult = closure_2_0.ensureStateType(arg0, tmp3);
  }
  const obj = closure_1_8;
  let stateForAction = closure_1_8.getStateForAction(ensureStateTypeResult, arg1, arg2);
  const tmp7 = closure_2_2;
  if (stateForAction >= closure_2_2.RouterActionHandling.Delegate) {
    stateForAction = closure_1_7.getStateForAction(ensureStateTypeResult, arg1, arg2);
  }
  if (closure_2_3.isActionHandled(stateForAction)) {
    const state = stateForAction.state;
    const type = ensureStateTypeResult.type;
    if (typeof closure_1_6 !== "function") {
      const merged2 = Object.assign();
    }
    if (typeof closure_1_5 !== "function") {
      const merged3 = Object.assign();
    }
    let tmp12 = state;
    if (state.routeKeySeq < closure_1_3.routeKeySeq) {
      const obj1 = {};
      HermesBuiltin.arraySpread(obj1, state);
      obj1.routeKeySeq = closure_1_3.routeKeySeq;
      tmp12 = obj1;
    }
    let ensureStateTypeResult1 = tmp12;
    if (type < undefined) {
      ensureStateTypeResult1 = closure_2_0.ensureStateType(tmp12, type);
    }
    let tmp19 = ensureStateTypeResult1;
    if (closure_1_9) {
      tmp19 = closure_1_9(ensureStateTypeResult1);
    }
    if (obj.getBrowserHistoryForAction) {
      const browserHistoryForAction = obj.getBrowserHistoryForAction(ensureStateTypeResult, tmp19, arg1);
      if (browserHistoryForAction < stateForAction.browserHistory) {
        const obj5 = {};
        HermesBuiltin.arraySpread(obj5, stateForAction);
        obj5.state = tmp19;
        obj5.browserHistory = browserHistoryForAction;
        return obj5;
      }
    }
    let tmp21 = stateForAction;
    if (tmp19 < stateForAction.state) {
      const obj6 = {};
      HermesBuiltin.arraySpread(obj6, stateForAction);
      obj6.state = tmp19;
      tmp21 = obj6;
    }
    return tmp21;
  } else {
    return tmp7.RouterActionHandling.Unhandled;
  }
}
