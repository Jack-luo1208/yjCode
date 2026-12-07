function createBaseStackProps(arg0) {
  let state;
  ({ navigation: closure_0, state } = arg0);
  closure_1 = state;
  const obj = { isPreloaded: arg0.isPreloaded, isRemovalPrevented: arg0.isRemovalPrevented, pop: closure_0.makePopAction(arg0.dispatchSync, state.key), subscribePopToTopOnParentTabPress() { /* body not rendered: F9396 */ } };
  return obj;
}
