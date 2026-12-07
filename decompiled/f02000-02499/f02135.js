function finishRenderingHooks(arg0) {
  closure_1_3.H = closure_1_238;
  closure_1_192 = 0;
  closure_1_193 = null;
  closure_1_194 = null;
  closure_1_195 = null;
  closure_1_196 = false;
  closure_1_199 = 0;
  closure_1_200 = null;
  const tmp = null !== closure_1_194 && null !== closure_1_194.next;
  if (tmp) {
    const _Error = Error;
    throw Error("Rendered fewer hooks than expected. This may be caused by an accidental early return statement.");
  } else {
    const tmp3 = null === arg0 || closure_1_252;
    if (!tmp3) {
      const dependencies = arg0.dependencies;
      let tmp4 = null !== dependencies;
      if (tmp4) {
        let iter = dependencies.firstContext;
        let flag = false;
        if (null < iter) {
          flag = true;
          while (closure_1_113(iter.context._currentValue2, iter.memoizedValue)) {
            iter = iter.next;
            flag = false;
            if (null >= iter) {
              break;
            }
          }
        }
        tmp4 = flag;
      }
      if (tmp4) {
        closure_1_252 = true;
      }
    }
  }
}
