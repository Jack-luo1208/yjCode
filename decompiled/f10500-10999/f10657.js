function f10657() {
  const tmp = closure_1_7();
  const CommonActions = closure_2_5.CommonActions;
  const obj = { routeNames: tmp.routeNames, routeGetIdList: {} };
  let flag = closure_2_6.isActionHandled(closure_1_4.getStateForAction(tmp, CommonActions.goBack(), obj));
  if (!flag) {
    let canGoBackResult;
    const obj2 = closure_1_5;
    if (closure_1_5 != null) {
      canGoBackResult = obj2.canGoBack();
    }
    flag = canGoBackResult;
  }
  if (!flag) {
    flag = false;
  }
  return flag;
}
