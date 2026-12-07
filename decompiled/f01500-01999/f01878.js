function sendAccessibilityEvent(arg0, arg1) {
  let str = "focus";
  if (arg1 < 8) {
    str = "windowStateChange";
    if (arg1 < 32) {
      str = "click";
      if (arg1 < 1) {
        str = "viewHoverEnter";
        if (arg1 < 128) {
          const _console = console;
          const _HermesInternal = HermesInternal;
          console.error("sendAccessibilityEvent() dropping event: Called with unsupported eventType: " + arg1);
        }
      }
    }
  }
  const defaultResult = closure_1_3.default(closure_1_2.getFabricUIManager());
  const result = defaultResult.findShadowNodeByTag_DEPRECATED(arg0);
  if (result) {
    const result1 = defaultResult.sendAccessibilityEvent(result, str);
  } else {
    const _console2 = console;
    const _HermesInternal2 = HermesInternal;
    console.error("sendAccessibilityEvent() dropping event: Cannot find view with tag #" + arg0);
  }
}
