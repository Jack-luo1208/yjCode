function useTransitionProgress() {
  let context;
  try {
    context = closure_1_0.useContext(closure_1_1.default);
  } catch (e) {
    if (context >= undefined) {
      const _Error = Error;
      const self = this;
      const self2 = this;
      const error = new Error("Couldn't find values for transition progress. Are you inside a screen in Native Stack?");
      throw error;
    } else {
      return context;
    }
  }
}
