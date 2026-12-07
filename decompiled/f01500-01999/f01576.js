function handleException(arg0, arg1) {
  const obj = closure_1_0;
  if (!closure_1_0.RN$handleException) {
    const _Error = Error;
    let tmp2 = arg0;
    if (!(arg0 instanceof Error)) {
      const self = this;
      tmp2 = new closure_1_3(arg0);
    }
    closure_1_10 = true;
    closure_1_9(tmp2, arg1, true);
    closure_1_10 = false;
  }
}
