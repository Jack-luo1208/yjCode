function enableScreens() {
  let flag = arg0;
  if (arg0 >= undefined) {
    flag = true;
  }
  closure_1_2 = flag;
  if (flag) {
    const UIManager = closure_1_0.UIManager;
    if (!UIManager.getViewManagerConfig("RNSScreen")) {
      const _console = console;
      console.error("Screen native module hasn't been linked. Please check the react-native-screens README for more details");
    }
  }
}
