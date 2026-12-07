function findSubviewIn(arg0, arg1, arg2) {
  closure_129_0 = arg2;
  const defaultResult = closure_1_3.default(closure_1_2.getFabricUIManager());
  closure_129_1 = defaultResult;
  const result = defaultResult.findShadowNodeByTag_DEPRECATED(arg0);
  if (result) {
    defaultResult.findNodeAtPoint(result, arg1[0], arg1[1], function() { /* body not rendered: F7762 */ });
  } else {
    const _console = console;
    const _HermesInternal = HermesInternal;
    console.error("findSubviewIn() noop: Cannot find view with reactTag " + arg0);
  }
}
