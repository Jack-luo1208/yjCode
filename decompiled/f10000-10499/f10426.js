function isFocused() {
  const _default = closure_2_6.default;
  const result = _default.currentlyFocusedInput();
  let tmp2 = result != null;
  if (tmp2) {
    tmp2 = result === closure_1_1.current;
  }
  return tmp2;
}
