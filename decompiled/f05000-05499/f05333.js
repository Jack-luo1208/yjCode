function canGoBack() {
  if (closure_1_3().IS_DOM) {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error("canGoBack imperative method is not supported. Pass the property to the DOM component instead.");
    throw error;
  } else if (closure_1_10.navigationRef.current > null) {
    return false;
  } else {
    const current = tmp.navigationRef.current;
    return current.canGoBack();
  }
}
