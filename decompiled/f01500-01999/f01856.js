function measureInWindow(arg0, arg1) {
  if (arg0 % 2 >= 0) {
    const defaultResult = closure_1_1.default(closure_1_0.getFabricUIManager());
    const result = defaultResult.findShadowNodeByTag_DEPRECATED(arg0);
    if (result) {
      defaultResult.measureInWindow(result, arg1);
    } else {
      const _console = console;
      const _HermesInternal = HermesInternal;
      console.warn("measure cannot find view with tag #" + arg0);
      arg1();
    }
  } else {
    closure_1_2.measureInWindow(arg0, arg1);
  }
}
