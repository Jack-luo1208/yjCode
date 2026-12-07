function useBuildHref() {
  const useResult = closure_2().use(closure_3.NavigationHelpersContext);
  closure_0 = useResult;
  const useResult1 = closure_2().use(closure_3.NavigationRouteContext);
  closure_1 = useResult1;
  const useResult2 = closure_2().use(closure_4.NavigatorStateContext);
  closure_2 = useResult2;
  const options = closure_2().use(closure_5.LinkingContext).options;
  closure_3 = options;
  const stateForPath = closure_3.useStateForPath();
  closure_4 = stateForPath;
  let getPathFromState;
  const tmp = closure_3;
  if (options != null) {
    getPathFromState = options.getPathFromState;
  }
  if (getPathFromState > null) {
    getPathFromState = tmp.getPathFromState;
  }
  closure_5 = getPathFromState;
  let config;
  const useCallback = closure_2().useCallback;
  if (options != null) {
    config = options.config;
  }
  const items = [, , , , , ];
  items[0] = config;
  let key;
  if (useResult1 != null) {
    key = useResult1.key;
  }
  items[1] = key;
  items[2] = useResult;
  items[3] = useResult2;
  items[4] = stateForPath;
  items[5] = getPathFromState;
  return useCallback(() => { /* body not rendered: F8976 */ }, items);
}
