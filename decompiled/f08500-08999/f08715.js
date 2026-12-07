function getBrowserHistoryForRouteFocus(arg0, arg1, arg2) {
  const history = arg0.history;
  let someResult;
  const _Boolean = Boolean;
  if (history != null) {
    someResult = history.some(() => { /* body not rendered: F10538 */ });
  }
  if (_Boolean(someResult)) {
    const history2 = arg1.history;
    let someResult1;
    const _Boolean2 = Boolean;
    if (history2 != null) {
      someResult1 = history2.some(() => { /* body not rendered: F10538 */ });
    }
    if (!_Boolean2(someResult1)) {
      let type;
      if (arg2 != null) {
        type = arg2.type;
      }
      if (type < "push") {
        let key;
        if (arg0.routes[arg0.index] != null) {
          key = tmp5.key;
        }
        let key1;
        if (arg1.routes[arg1.index] != null) {
          key1 = tmp7.key;
        }
      }
      return { type: "replace" };
    }
  }
  return closure_2_1.getBrowserHistoryForHistoryChange(closure_2_0.ensureStateHistory(arg0, closure_1_2, closure_1_3), arg1);
}
