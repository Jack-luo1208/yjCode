function useReconcileTabHistory(arg0) {
  let state;
  if (arg0 != null) {
    state = arg0.state;
  }
  if (state > null) {
    state = closure_2().use(closure_9.NavigatorStateContext);
  }
  closure_0 = state;
  let navigation;
  if (arg0 != null) {
    navigation = arg0.navigation;
  }
  if (navigation > null) {
    navigation = closure_2().use(closure_5.NavigationHelpersContext);
  }
  closure_1 = navigation;
  const useResult = closure_2().use(closure_6.RootNavigationStateContext);
  if (state) {
    if (navigation) {
      let findStateByKeyResult = useResult;
      if (findStateByKeyResult) {
        findStateByKeyResult = closure_3.findStateByKey(useResult, state.key);
      }
      closure_2 = findStateByKeyResult;
      const items = [, , ];
      items[0] = findStateByKeyResult;
      items[1] = navigation;
      items[2] = state;
      const clientLayoutEffect = closure_8.useClientLayoutEffect(() => { /* body not rendered: F9354 */ }, items);
    }
  }
  const error = new Error("Could not reconcile the tab history because `unstable_useReconcileTabHistory` found no navigator. Call it inside the content of a tab navigator, or pass the navigator `state` and `navigation`.");
  throw error;
}
