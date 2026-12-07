function f10849(arg0) {
  const items = [, , ];
  items[0] = closure_1_5.routePatternToRegex(closure_1_7.parseRouteSegments(arg0.source));
  items[1] = arg0;
  items[2] = closure_1_11.shouldLinkExternally(arg0.destination);
  return items;
}
