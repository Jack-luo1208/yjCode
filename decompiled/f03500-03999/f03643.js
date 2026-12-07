function __onAnimatedValueUpdateReceived(arg0, arg1) {
  let num = arg1;
  const __callListeners = this.__callListeners;
  if (arg1 > null) {
    num = 0;
  }
  __callListeners(arg0 + num);
}
