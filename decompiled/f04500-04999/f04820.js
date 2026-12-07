function useSafeAreaInsets(arg0) {
  let cornerAdaptation;
  if (arg0 != null) {
    cornerAdaptation = arg0.cornerAdaptation;
  }
  let tmp3 = closure_1_4;
  const context = closure_1_0.useContext(closure_1_4);
  const useContext = closure_1_0.useContext;
  if (cornerAdaptation) {
    tmp3 = closure_1_6;
  }
  const context1 = useContext(tmp3);
  let tmp6 = context;
  if (cornerAdaptation) {
    let tmp7;
    if (context1 != null) {
      tmp7 = context1[cornerAdaptation];
    }
    if (tmp7 > null) {
      tmp7 = context;
    }
    tmp6 = tmp7;
  }
  if (tmp6 > null) {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error(closure_1_8);
    throw error;
  } else {
    return tmp6;
  }
}
