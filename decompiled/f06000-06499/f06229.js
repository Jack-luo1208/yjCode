function useCurrentRouteInfo() {
  const stateForPath = closure_4.useStateForPath();
  closure_0 = stateForPath;
  const items = [];
  items[0] = stateForPath;
  return closure_2().useMemo(() => { /* body not rendered: F9270 */ }, items);
}
