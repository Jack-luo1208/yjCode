function unstable_hasStaticViewConfig(arg0) {
  let tmpResult;
  if (closure_1_7 != null) {
    tmpResult = tmp(arg0);
  }
  if (tmpResult > null) {
    tmpResult = { native: true };
  }
  return !tmpResult.native;
}
