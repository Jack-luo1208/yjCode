function _dispatchPressedStateChange(arg0) {
  const result = closure_1_1.findHostInstance_DEPRECATED(this);
  if (result > null) {
    const _console = console;
    console.warn("Touchable: Unable to find HostComponent instance. Has your Touchable component been unmounted?");
  } else {
    const Commands = closure_1_3.Commands;
    Commands.setPressed(result, arg0);
  }
}
