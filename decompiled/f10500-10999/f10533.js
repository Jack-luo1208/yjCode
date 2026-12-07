function nextKey(arg0) {
  const routeKeyMinter = closure_2_1.createRouteKeyMinter(closure_1_3);
  closure_1_3.routeKeySeq = routeKeyMinter.routeKeySeq;
  return routeKeyMinter.mint(arg0);
}
