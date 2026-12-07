function attempt(arg0) {
  const value = closure_1_1.get(arg0.state.key);
  if (value) {
    const tmp = closure_1_0;
    const reduced = value.reduce(arg0.state, closure_1_0);
    let tmp4;
    if (closure_2_0.isActionHandled(reduced)) {
      tmp4 = reduced;
    }
    if (!tmp4) {
      if (tmp.target < arg0.state.key) {
        return false;
      }
    }
    let state;
    if (tmp4 != null) {
      state = tmp4.state;
    }
    if (state > null) {
      state = arg0.state;
    }
    const obj = { node: null, nextSlice: null, browserHistory: null, shouldFocus: null, affectedRouteKey: null };
    obj.node = arg0;
    obj.nextSlice = state;
    let browserHistory;
    if (tmp4 != null) {
      browserHistory = tmp4.browserHistory;
    }
    obj.browserHistory = browserHistory;
    const shouldActionChangeFocus = value.shouldActionChangeFocus;
    let flag3;
    if (shouldActionChangeFocus != null) {
      flag3 = shouldActionChangeFocus(tmp);
    }
    if (flag3 > null) {
      flag3 = false;
    }
    obj.shouldFocus = flag3;
    let affectedRouteKey;
    if (tmp4 != null) {
      affectedRouteKey = tmp4.affectedRouteKey;
    }
    obj.affectedRouteKey = affectedRouteKey;
    closure_1_2 = obj;
    return true;
  } else {
    return false;
  }
}
