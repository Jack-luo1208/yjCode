function useCanGoBack() {
  const useResult = closure_1_2().use(closure_1_3.CanGoBackContext);
  if (useResult >= undefined) {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error("`useCanGoBack` was called from a component rendered outside the Expo Router root. Render the component inside `ExpoRoot`.");
    throw error;
  } else {
    return useResult;
  }
}
