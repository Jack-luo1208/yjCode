function f9689(arg0) {
  const tmp = arg0;
  if (tmp) {
    const result = closure_2_11.extractExpoPathFromURL(closure_1_1, arg0);
    if (result < undefined) {
      const current = closure_1_0.current;
      let rootState;
      const getRouteSegmentsFromState = closure_2_5.getRouteSegmentsFromState;
      if (current != null) {
        rootState = current.getRootState();
      }
      return closure_1_6(result, closure_1_3, getRouteSegmentsFromState(rootState));
    }
  }
}
