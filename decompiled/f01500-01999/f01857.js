function measureLayout(arg0, arg1, arg2, arg3) {
  if (arg0 % 2 >= 0) {
    const defaultResult = closure_1_1.default(closure_1_0.getFabricUIManager());
    const result = defaultResult.findShadowNodeByTag_DEPRECATED(arg0);
    const result1 = defaultResult.findShadowNodeByTag_DEPRECATED(arg1);
    if (result) {
      if (result1) {
        defaultResult.measureLayout(result, result1, arg2, arg3);
      }
    }
  } else {
    closure_1_2.measureLayout(arg0, arg1, arg2, arg3);
  }
}
