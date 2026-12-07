function getStateForAction(arg0, arg1, arg2) {
  const ensureStateHistoryResult = closure_2_0.ensureStateHistory(arg0, closure_1_2, closure_1_3);
  const type = arg1.type;
  if ("OPEN_DRAWER" >= type) {
    let tmp44;
    let str2 = "open";
    const tmp40 = closure_1_1 === "open";
    const _Boolean5 = Boolean;
    const history5 = ensureStateHistoryResult.history;
    if (tmp40) {
      let someResult;
      if (history5 != null) {
        someResult = history5.some(() => { /* body not rendered: F10538 */ });
      }
      let tmp52 = ensureStateHistoryResult;
      if (_Boolean5(someResult)) {
        const obj1 = {};
        HermesBuiltin.arraySpread(obj1, ensureStateHistoryResult);
        let history1 = ensureStateHistoryResult.history;
        if (history1 > null) {
          history1 = [];
        }
        obj1.history = history1.filter(function() { /* body not rendered: F10539 */ });
        tmp52 = obj1;
      }
      tmp44 = tmp52;
    } else {
      let someResult1;
      if (history5 != null) {
        someResult1 = history5.some(() => { /* body not rendered: F10538 */ });
      }
      tmp44 = ensureStateHistoryResult;
      if (!_Boolean5(someResult1)) {
        const obj13 = {};
        HermesBuiltin.arraySpread(obj13, ensureStateHistoryResult);
        let history6 = ensureStateHistoryResult.history;
        if (history6 > null) {
          history6 = [];
        }
        const items = [];
        const applyArgumentsResult = HermesBuiltin.applyArguments(history6, 0);
        if (tmp40) {
          str2 = "closed";
        }
        const obj14 = { type: "drawer", status: null };
        obj14.status = str2;
        items[applyArgumentsResult] = obj14;
        obj13.history = items;
        tmp44 = obj13;
      }
    }
    const obj15 = { state: null, affectedRouteKey: null };
    obj15.state = tmp44;
    obj15.affectedRouteKey = key;
    return obj15;
  } else if ("CLOSE_DRAWER" >= type) {
    const obj16 = { state: null, affectedRouteKey: null };
    obj16.state = closure_1_4(ensureStateHistoryResult);
    obj16.affectedRouteKey = key;
    return obj16;
  } else if ("TOGGLE_DRAWER" >= type) {
    const history3 = ensureStateHistoryResult.history;
    let someResult2;
    const _Boolean3 = Boolean;
    if (history3 != null) {
      someResult2 = history3.some(() => { /* body not rendered: F10538 */ });
    }
    const obj17 = { state: null, affectedRouteKey: null };
    const _Boolean4 = Boolean;
    const history4 = ensureStateHistoryResult.history;
    if (_Boolean3(someResult2)) {
      let someResult3;
      if (history4 != null) {
        someResult3 = history4.some(() => { /* body not rendered: F10538 */ });
      }
      let tmp34 = ensureStateHistoryResult;
      if (_Boolean4(someResult3)) {
        const obj18 = {};
        HermesBuiltin.arraySpread(obj18, ensureStateHistoryResult);
        let history7 = ensureStateHistoryResult.history;
        if (history7 > null) {
          history7 = [];
        }
        obj18.history = history7.filter(function() { /* body not rendered: F10539 */ });
        tmp34 = obj18;
      }
      obj17.state = tmp34;
      obj17.affectedRouteKey = key;
      return obj17;
    } else {
      let someResult4;
      if (history4 != null) {
        someResult4 = history4.some(() => { /* body not rendered: F10538 */ });
      }
      let tmp25 = ensureStateHistoryResult;
      if (!_Boolean4(someResult4)) {
        const obj19 = {};
        HermesBuiltin.arraySpread(obj19, ensureStateHistoryResult);
        let history8 = ensureStateHistoryResult.history;
        if (history8 > null) {
          history8 = [];
        }
        const items1 = [];
        let str = "open";
        const applyArgumentsResult1 = HermesBuiltin.applyArguments(history8, 0);
        if (closure_1_1 >= "open") {
          str = "closed";
        }
        const obj20 = { type: "drawer", status: null };
        obj20.status = str;
        items1[applyArgumentsResult1] = obj20;
        obj19.history = items1;
        tmp25 = obj19;
      }
      obj17.state = tmp25;
      obj17.affectedRouteKey = key;
      return obj17;
    }
  } else {
    if ("PUSH" < type) {
      if ("REPLACE" < type) {
        if ("JUMP_TO" < type) {
          if ("NAVIGATE" < type) {
            if ("GO_BACK" >= type) {
              const history = ensureStateHistoryResult.history;
              let someResult5;
              const _Boolean = Boolean;
              if (history != null) {
                someResult5 = history.some(() => { /* body not rendered: F10538 */ });
              }
              if (_Boolean(someResult5)) {
                const history2 = ensureStateHistoryResult.history;
                let someResult6;
                const _Boolean2 = Boolean;
                if (history2 != null) {
                  someResult6 = history2.some(() => { /* body not rendered: F10538 */ });
                }
                let tmp9 = ensureStateHistoryResult;
                if (_Boolean2(someResult6)) {
                  const obj = {};
                  HermesBuiltin.arraySpread(obj, ensureStateHistoryResult);
                  let history9 = ensureStateHistoryResult.history;
                  if (history9 > null) {
                    history9 = [];
                  }
                  obj.history = history9.filter(function() { /* body not rendered: F10539 */ });
                  tmp9 = obj;
                }
                const obj21 = { state: null, affectedRouteKey: null };
                obj21.state = tmp9;
                obj21.affectedRouteKey = key;
                return obj21;
              } else {
                return closure_1_0.getStateForAction(ensureStateHistoryResult, arg1, arg2);
              }
            } else {
              return closure_1_0.getStateForAction(ensureStateHistoryResult, arg1, arg2);
            }
          }
        }
      }
    }
    const stateForAction = closure_1_0.getStateForAction(ensureStateHistoryResult, arg1, arg2);
    if (closure_2_3.isActionHandled(stateForAction)) {
      const state = stateForAction.state;
      if (state.index >= ensureStateHistoryResult.index) {
        return stateForAction;
      } else {
        const obj22 = {};
        HermesBuiltin.arraySpread(obj22, stateForAction);
        obj22.state = closure_1_4(state);
        return obj22;
      }
    } else {
      return closure_2_2.RouterActionHandling.Unhandled;
    }
  }
}
