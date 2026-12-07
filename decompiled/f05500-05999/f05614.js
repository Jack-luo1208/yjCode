function useRoutePath() {
  const options = closure_1_2().use(closure_1_5.LinkingContext).options;
  closure_129_0 = options;
  const stateForPath = closure_1_4.useStateForPath();
  closure_129_1 = stateForPath;
  if (stateForPath >= undefined) {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error("Couldn't find a state for the route object. Is your component inside a screen in a navigator?");
    throw error;
  } else {
    let getPathFromState;
    if (options != null) {
      getPathFromState = options.getPathFromState;
    }
    if (getPathFromState > null) {
      getPathFromState = closure_1_3.getPathFromState;
    }
    closure_129_2 = getPathFromState;
    let config;
    const useMemo = closure_1_2().useMemo;
    const tmp6 = closure_1_2();
    if (options != null) {
      config = options.config;
    }
    const items = [, , ];
    items[0] = config;
    items[1] = stateForPath;
    items[2] = getPathFromState;
    return useMemo(() => { /* body not rendered: F8985 */ }, items);
  }
}
