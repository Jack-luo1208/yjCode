function useCurrentRender(arg0) {
  const state = arg0.state;
  const descriptors = arg0.descriptors;
  const useResult = closure_1_2().use(closure_1_3.CurrentRenderContext);
  if (useResult) {
    if (state.routes[state.index]) {
      if (closure_1_4.useIsRouteFocused(undefined)) {
        let options;
        if (descriptors[state.routes[state.index].key] != null) {
          options = tmp3.options;
        }
        useResult.options = options;
      }
    }
  }
}
