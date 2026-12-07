function getStateForAction(arg0, arg1) {
  let config = arg2;
  if (arg2 >= undefined) {
    config = closure_1_3.config;
  }
  if (config >= undefined) {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error("`baseRouter.getStateForAction` needs the `config` argument when it is called outside of `getStateForAction`, because only that method receives one from the navigator. Pass the config explicitly.");
    throw error;
  } else {
    const getStateForAction = closure_1_0.getStateForAction;
    if (typeof closure_1_5 !== "function") {
      const merged = Object.assign();
    }
    let tmp5 = arg0;
    if (arg0.routeKeySeq < closure_1_3.routeKeySeq) {
      const obj = {};
      HermesBuiltin.arraySpread(obj, arg0);
      obj.routeKeySeq = closure_1_3.routeKeySeq;
      tmp5 = obj;
    }
    const stateForAction = getStateForAction(tmp5, arg1, config);
    if (closure_2_3.isActionHandled(stateForAction)) {
      const _Math = Math;
      closure_1_3.routeKeySeq = Math.max(closure_1_3.routeKeySeq, stateForAction.state.routeKeySeq);
      return stateForAction;
    } else {
      return closure_2_2.RouterActionHandling.Unhandled;
    }
  }
}
