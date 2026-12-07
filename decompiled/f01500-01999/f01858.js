function measureLayoutRelativeToParent(arg0, arg1, arg2) {
  closure_129_0 = arg2;
  if (arg0 % 2 >= 0) {
    const _console = console;
    console.warn("RCTUIManager.measureLayoutRelativeToParent method is deprecated and it will not be implemented in newer versions of RN (Fabric) - T47686450");
    const defaultResult = closure_1_1.default(closure_1_0.getFabricUIManager());
    const result = defaultResult.findShadowNodeByTag_DEPRECATED(arg0);
    if (result) {
      defaultResult.measure(result, () => { /* body not rendered: F7758 */ });
    }
  } else {
    const result1 = closure_1_2.measureLayoutRelativeToParent(arg0, arg1, arg2);
  }
}
