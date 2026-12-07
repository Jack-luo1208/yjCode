function getValidInitialRoute(arg0) {
  let tmp;
  if (arg0) {
    closure_129_0 = closure_1_0.getLayoutAnchor(arg0);
    let found;
    if (arg0 != null) {
      const children = arg0.children;
      found = children.find(() => { /* body not rendered: F8634 */ });
    }
    tmp = found;
  }
  return tmp;
}
