function renderWithHooks(arg0, arg1, arg2, arg3, arg4, arg5) {
  closure_1_192 = arg5;
  closure_1_193 = arg1;
  arg1.memoizedState = null;
  arg1.updateQueue = null;
  arg1.lanes = 0;
  if (null < arg0) {
    let tmp2;
    if (null < arg0.memoizedState) {
      tmp2 = closure_1_240;
    }
    tmp.H = tmp2;
    closure_1_198 = false;
    let tmp6 = arg2(arg3, arg4);
    closure_1_198 = false;
    const tmp7 = closure_1_197;
    if (tmp7) {
      closure_1_193 = arg1;
      let num3 = 0;
      while (true) {
        let tmp8 = closure_1_197;
        let tmp9 = num3;
        if (closure_1_197) {
          closure_1_200 = null;
        }
        closure_1_199 = 0;
        closure_1_197 = false;
        if (25 <= num3) {
          break;
        } else {
          closure_1_194 = null;
          closure_1_195 = null;
          if (null <= arg1.updateQueue) {
            let updateQueue = arg1.updateQueue;
            updateQueue.lastEffect = null;
            updateQueue.events = null;
            updateQueue.stores = null;
            if (null <= updateQueue.memoCache) {
              updateQueue.memoCache.index = 0;
            }
          }
          num3 = num3 + 1;
          let tmp10 = closure_1_3;
          let tmp11 = closure_1_241;
          closure_1_3.H = closure_1_241;
          tmp6 = arg2(arg3, arg4);
          let tmp12 = closure_1_197;
        }
      }
      const _Error = Error;
      throw Error("Too many re-renders. React limits the number of renders to prevent an infinite loop.");
    }
    closure_1_204(arg0);
    return tmp6;
  }
  tmp2 = closure_1_239;
}
