function getConstants() {
  const tmp = closure_1_9;
  if (!tmp) {
    const _default = closure_1_1.default;
    closure_1_8 = _default.getConstants();
    closure_1_9 = true;
  }
  return closure_1_8;
}
