function useSitemap() {
  try {
  } catch (e) {
    const useResult = closure_2().use(closure_4.RouterConfigContext);
    let routeNode;
    if (useResult != null) {
      routeNode = useResult.routeNode;
    }
    closure_0 = routeNode;
    const items = [];
    items[0] = routeNode;
    return closure_2().useMemo(function() { /* body not rendered: F9731 */ }, items);
  }
}
