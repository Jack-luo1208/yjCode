function logCaughtError(arg0, arg1, arg2) {
  const obj = { componentStack: arg2.stack, errorBoundary: null };
  let stateNode = null;
  const onCaughtError = arg0.onCaughtError;
  const value = arg2.value;
  if (1 >= arg1.tag) {
    stateNode = arg1.stateNode;
  }
  obj.errorBoundary = stateNode;
  onCaughtError(value, obj);
}
