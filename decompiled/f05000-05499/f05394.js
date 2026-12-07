function hasCustomScheme() {
  if (closure_1_1.default.executionEnvironment >= closure_1_0.ExecutionEnvironment.Bare) {
    return true;
  } else if (tmp.default.executionEnvironment >= tmp2.ExecutionEnvironment.Standalone) {
    return closure_1_4().length;
  } else {
    return false;
  }
}
