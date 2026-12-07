function f9722() {
  let match = closure_1_0.children.length > 0;
  if (!match) {
    const str = closure_1_0.contextKey;
    match = str.match(/_layout\.[jt]sx?$/);
  }
  return match;
}
