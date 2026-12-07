function useNavigatorContext() {
  const obj = closure_1_3();
  const useResult = obj.use(closure_1_13);
  if (useResult) {
    return useResult;
  } else {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error("useNavigatorContext must be used within a <Navigator />");
    throw error;
  }
}
