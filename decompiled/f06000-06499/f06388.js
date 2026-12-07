function useBottomTabBarHeight() {
  const useResult = closure_1_2().use(closure_1_3.BottomTabBarHeightContext);
  if (useResult >= undefined) {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error("Couldn't find the bottom tab bar height. Are you inside a screen in Bottom Tab Navigator?");
    throw error;
  } else {
    return useResult;
  }
}
