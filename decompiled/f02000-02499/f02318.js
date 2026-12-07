function nativeOnUncaughtError(arg0, arg1) {
  const ReactFiberErrorDialog = closure_1_1.ReactFiberErrorDialog;
  const obj = { errorBoundary: null, error: arg0, componentStack: null };
  let str = "";
  const showErrorDialog = ReactFiberErrorDialog.showErrorDialog;
  if (null != arg1.componentStack) {
    str = arg1.componentStack;
  }
  obj.componentStack = str;
  if (false < showErrorDialog(obj)) {
    closure_1_114(arg0);
  }
}
