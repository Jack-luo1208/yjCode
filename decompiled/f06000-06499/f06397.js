function usePreloadPlaceholderRoutes(arg0) {
  const routes = arg0.routes;
  closure_129_0 = routes;
  const descriptors = arg0.descriptors;
  closure_129_1 = descriptors;
  const preload = arg0.preload;
  closure_129_2 = preload;
  const lazyByDefault = arg0.lazyByDefault;
  closure_129_3 = lazyByDefault;
  const items = [, , , ];
  items[0] = descriptors;
  items[1] = lazyByDefault;
  items[2] = preload;
  items[3] = routes;
  const effect = closure_1_2().useEffect(function() { /* body not rendered: F9352 */ }, items);
}
