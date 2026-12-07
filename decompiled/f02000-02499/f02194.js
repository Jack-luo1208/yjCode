function logUncaughtError(arg0, arg1) {
  const obj = { componentStack: arg1.stack };
  arg0.onUncaughtError(arg1.value, obj);
}
