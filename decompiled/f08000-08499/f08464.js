function f8464(arg0) {
  const tmp = closure_1_0;
  if (!tmp) {
    if (closure_1_2.currentState < arg0.app_state) {
      tmp3.currentState = arg0.app_state;
      closure_1_1.emit("appStateDidChange", arg0);
    }
  }
}
