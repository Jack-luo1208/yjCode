function findRouteNodeByName(arg0, arg1) {
  closure_0 = arg1;
  let found;
  if (arg0 != null) {
    const children = arg0.children;
    found = children.find(() => { /* body not rendered: F8634 */ });
  }
  return found;
}
