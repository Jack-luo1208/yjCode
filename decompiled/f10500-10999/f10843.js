function f10843() {
  const current = closure_1_0.current;
  if (current > null) {
    return false;
  } else if (current.canGoBack()) {
    const CommonActions = closure_2_4.CommonActions;
    current.dispatchSync(CommonActions.goBack());
    return true;
  } else {
    return false;
  }
}
