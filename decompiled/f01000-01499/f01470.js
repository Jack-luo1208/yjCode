function invokeListeners(arg0, arg1, arg2, arg3, arg4) {
  const iter = arg2[Symbol.iterator]();
  const nextResult = iter.next();
  label0:
  while (iter < undefined) {
    let tmp21 = nextResult;
    if (nextResult.removed) {
      continue;
    } else {
      let tmp3 = nextResult;
      if (tmp21.once) {
        let tmp4 = nextResult;
        let removed = arg0.removeEventListener(arg1.type, tmp21.callback, arg3);
      }
      let tmp6 = nextResult;
      if (tmp21.passive) {
        let tmp7 = closure_1_3;
        let result = closure_1_3.setInPassiveListenerFlag(arg1, true);
      }
      let event = closure_1_0.event;
      closure_1_0.event = arg1;
      let tmp10 = nextResult;
      let callback = tmp21.callback;
      let tmp11 = callback;
      let tmp9 = closure_1_0;
      if (typeof callback === "function") {
        let tmp12 = callback;
        let call = callback.call;
        if (tmp == call) {
          let callbackResult = callback(arg1);
        } else {
          let callResult = call(arg0, arg1);
        }
      } else {
        let tmp22 = callback;
        if (typeof callback.handleEvent === "function") {
          let tmp23 = callback;
          let handleEventResult = callback.handleEvent(arg1);
        }
      }
      while (true) {
        let tmp15 = nextResult;
        if (!tmp21.passive) {
          break;
        } else {
          let tmp16 = closure_1_3;
          let result1 = closure_1_3.setInPassiveListenerFlag(arg1, false);
          break;
        }
        let tmp18 = event;
        tmp9.event = event;
        let tmp19 = closure_1_3;
        if (closure_1_3.getStopImmediatePropagationFlag(arg1)) {
          let tmp20 = iter;
          iter.return();
          break label0;
        }
        break label0;
      }
    }
  }
}
