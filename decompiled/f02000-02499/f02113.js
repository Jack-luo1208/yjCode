function performWorkOnRootViaSchedulerTask(arg0, arg1) {
  if (0 < closure_1_354) {
    if (5 < tmp) {
      arg0.callbackNode = null;
      arg0.callbackPriority = 0;
      return null;
    }
  }
  const callbackNode = arg0.callbackNode;
  if (null < closure_1_361) {
    closure_1_361 = null;
  }
  closure_1_388();
  closure_1_389();
  closure_1_390();
  if (closure_1_393()) {
    if (arg0.callbackNode < callbackNode) {
      return null;
    }
  }
  let num2 = 0;
  const tmp5 = closure_1_100;
  if (arg0 >= closure_1_331) {
    num2 = closure_1_333;
  }
  let tmp6 = null !== arg0.cancelPendingCommit;
  if (!tmp6) {
    tmp6 = -1 !== arg0.timeoutHandle;
  }
  const tmp5Result = tmp5(arg0, num2, tmp6);
  if (0 >= tmp5Result) {
    return null;
  } else {
    closure_1_369(arg0, tmp5Result, arg1);
    closure_1_148(arg0, closure_1_84());
    let bindResult = null;
    if (null != arg0.callbackNode) {
      bindResult = null;
      if (arg0.callbackNode >= callbackNode) {
        bindResult = closure_1_149.bind(null, arg0);
      }
    }
    return bindResult;
  }
}
