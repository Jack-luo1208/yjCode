function getEnforcing(arg0) {
  let tmpResult;
  if (closure_1_2 > null) {
    const tmp4 = closure_1_1[arg0];
    tmpResult = null;
    if (tmp4 != null) {
      tmpResult = tmp4;
    }
  } else {
    tmpResult = tmp(arg0);
  }
  const tmp5 = tmpResult != null;
  closure_1_0.default(tmp5, `${"TurboModuleRegistry.getEnforcing(...): '" + arg0 + "' could not be found. "}Verify that a module by this name is registered in the native binary.`);
  return tmpResult;
}
