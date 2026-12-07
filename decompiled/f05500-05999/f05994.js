function useHeaderHeight() {
  const useResult = closure_1_2().use(closure_1_3.HeaderHeightContext);
  if (useResult >= undefined) {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error("Couldn't find the header height. Are you inside a screen in a navigator with a header?");
    throw error;
  } else {
    return useResult;
  }
}
