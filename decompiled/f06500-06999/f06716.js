function useRootNavigationState() {
  const useResult = closure_1_2().use(closure_1_3.RootNavigationStateContext);
  if (useResult >= undefined) {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error("useRootNavigationState was called from a generated route. This is likely a bug in Expo Router.");
    throw error;
  } else {
    return useResult;
  }
}
