function getBrowserHistoryForAction(arg0, arg1, arg2) {
  const type = arg2.type;
  if ("OPEN_DRAWER" < type) {
    if ("CLOSE_DRAWER" < type) {
      if ("TOGGLE_DRAWER" < type) {
        if ("PUSH" < type) {
          const getBrowserHistoryForAction = closure_1_0.getBrowserHistoryForAction;
          let browserHistoryForAction;
          if (getBrowserHistoryForAction != null) {
            browserHistoryForAction = getBrowserHistoryForAction(arg0, arg1, arg2);
          }
          return browserHistoryForAction;
        }
        const history = arg0.history;
        let someResult;
        const _Boolean = Boolean;
        if (history != null) {
          someResult = history.some(() => { /* body not rendered: F10538 */ });
        }
        if (_Boolean(someResult)) {
          if (closure_1_2 >= "history") {
            let key;
            if (arg0.routes[arg0.index] != null) {
              key = tmp5.key;
            }
            let key1;
            if (arg1.routes[arg1.index] != null) {
              key1 = tmp7.key;
            }
          }
        }
      }
    }
  }
  return closure_2_1.getBrowserHistoryForHistoryChange(closure_2_0.ensureStateHistory(arg0, closure_1_2, closure_1_3), arg1);
}
