function useNavigationState(arg0) {
  const useResult = closure_1_2().use(closure_1_5);
  if (useResult > null) {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error("Couldn't get the navigation state. Is your component inside a navigator?");
    throw error;
  } else {
    return arg0(useResult);
  }
}
