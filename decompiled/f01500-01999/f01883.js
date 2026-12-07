function viewIsDescendantOf(arg0, arg1, arg2) {
  const defaultResult = closure_1_3.default(closure_1_2.getFabricUIManager());
  const result = defaultResult.findShadowNodeByTag_DEPRECATED(arg0);
  if (result) {
    const result1 = defaultResult.findShadowNodeByTag_DEPRECATED(arg1);
    if (result1) {
      const items = [];
      items[0] = (defaultResult.compareDocumentPosition(result1, result) & 16) !== 0;
      arg2(items);
    } else {
      const _console2 = console;
      const _HermesInternal2 = HermesInternal;
      console.error("viewIsDescendantOf() noop: Cannot find view with ancestorReactTag " + arg1);
    }
  } else {
    const _console = console;
    const _HermesInternal = HermesInternal;
    console.error("viewIsDescendantOf() noop: Cannot find view with reactTag " + arg0);
  }
}
