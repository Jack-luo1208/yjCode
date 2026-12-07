function getViewManagerConfig(arg0) {
  const tmp = closure_1_4;
  if (tmp) {
    if (typeof closure_1_5 !== "function") {
      const merged = Object.assign();
    }
    const tmp11 = closure_133_0;
    if (!tmp11) {
      closure_133_1 = closure_1_3.default(closure_1_4)();
      closure_133_0 = true;
    }
    const tmp14 = closure_133_1;
    if (!closure_133_1[arg0]) {
      const obj = closure_1_9;
      if (closure_1_9.getConstantsForViewManager) {
        tmp14[arg0] = obj.getConstantsForViewManager(arg0);
      }
    }
    return tmp14[arg0];
  } else {
    const _HermesInternal = HermesInternal;
    const _HermesInternal2 = HermesInternal;
    const combined = "getViewManagerConfig('" + arg0 + "')";
    const combined1 = "If '" + arg0 + "' has a ViewManager and you want to retrieve its native ViewConfig, please turn on the native ViewConfig interop layer. If you want to see if this component is registered with React Native, please call hasViewManagerConfig('" + arg0 + "') instead.";
    const _HermesInternal3 = HermesInternal;
    const _console = console;
    let str8 = "";
    const combined2 = "[ReactNative Architecture][JS] '" + combined + "' is not available in the new React Native architecture.";
    if (combined1) {
      const _HermesInternal4 = HermesInternal;
      str8 = " " + combined1;
    }
    error(combined2 + str8);
    return null;
  }
}
