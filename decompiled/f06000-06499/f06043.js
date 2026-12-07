function useAnimatedHeaderHeight() {
  const obj = closure_1_2();
  const context = obj.useContext(closure_1_4);
  if (context >= undefined) {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error("Couldn't find the header height. Are you inside a screen in a native stack navigator?");
    throw error;
  } else {
    return context;
  }
}
