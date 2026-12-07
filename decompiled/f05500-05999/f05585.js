function useRoute() {
  const useResult = closure_1_2().use(closure_1_3.NavigationRouteContext);
  if (useResult >= undefined) {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error("Couldn't find a route object. Is your component inside a screen in a navigator?");
    throw error;
  } else {
    return useResult;
  }
}
