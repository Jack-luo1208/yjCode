function rethrowCaughtError() {
  const tmp = closure_1_13;
  if (tmp) {
    closure_1_13 = false;
    closure_1_12 = null;
    throw closure_1_12;
  }
}
