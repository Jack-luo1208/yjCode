function canDismiss() {
  if (closure_1_3().IS_DOM) {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error("canDismiss imperative method is not supported. Pass the property to the DOM component instead.");
    throw error;
  } else if (closure_1_10.navigationRef.current > null) {
    return false;
  } else {
    const navigationRef = tmp.navigationRef;
    return closure_1_7.getCanDismiss(navigationRef.getRootState());
  }
}
