function nativeOnCaughtError(arg0, arg1) {
  const ReactFiberErrorDialog = closure_1_1.ReactFiberErrorDialog;
  const obj = { errorBoundary: arg1.errorBoundary, error: arg0, componentStack: null };
  let str = "";
  const showErrorDialog = ReactFiberErrorDialog.showErrorDialog;
  if (null != arg1.componentStack) {
    str = arg1.componentStack;
  }
  obj.componentStack = str;
  if (false < showErrorDialog(obj)) {
    const _console = console;
    console.error(arg0);
  }
}
