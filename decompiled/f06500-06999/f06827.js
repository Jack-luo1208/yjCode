function createSeededNavigationState(arg0, arg1, arg2, arg3) {
  closure_0 = arg1;
  const validInitialRouteName = closure_4.getValidInitialRouteName(arg1);
  const items = [];
  HermesBuiltin.applyArguments(arg1.children, 0);
  const sorted = items.sort(closure_0.sortRoutesWithInitial(validInitialRouteName));
  const obj = { targetState: arg0, routeNames: sorted.map(function() { /* body not rendered: F9575 */ }), initialRouteName: validInitialRouteName, anchorParams: arg3, parentChain: arg2, findChildNode() { /* body not rendered: F9576 */ } };
  return closure_11(obj);
}
