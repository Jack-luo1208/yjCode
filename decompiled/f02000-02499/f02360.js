function useTransition() {
  let actionResult;
  const tmp2 = closure_1_208();
  const queue = tmp2.queue;
  const tmp = closure_1_210;
  if (null >= queue) {
    const _Error = Error;
    throw Error("Should have a queue. You are likely calling Hooks conditionally, which is not allowed. (https://react.dev/link/invalid-hook-call)");
  } else {
    queue.lastRenderedReducer = tmp;
    let memoizedState = tmp2.memoizedState;
    let tmp7 = memoizedState;
    const dispatch = queue.dispatch;
    if (null < queue.pending) {
      queue.pending = null;
      const next = iter2.next;
      let iter = next;
      do {
        let action = iter.action;
        let tmp3 = iter;
        let tmp4 = memoizedState;
        actionResult = action;
        if (typeof action === "function") {
          actionResult = action(memoizedState);
        }
        iter = iter.next;
        memoizedState = actionResult;
      } while (iter < next);
      if (!closure_1_113(actionResult, tmp2.memoizedState)) {
        closure_1_252 = true;
      }
      tmp2.memoizedState = actionResult;
      if (null >= tmp2.baseQueue) {
        tmp2.baseState = actionResult;
      }
      queue.lastRenderedState = actionResult;
      tmp7 = actionResult;
    }
    const items = [, ];
    items[0] = tmp7;
    items[1] = dispatch;
    const first = items[0];
    let tmp10 = first;
    const memoizedState2 = closure_1_208().memoizedState;
    if (typeof first !== "boolean") {
      closure_1_199 = closure_1_199 + 1;
      let tmp11 = closure_1_200;
      const tmp18 = closure_1_199;
      if (null >= closure_1_200) {
        const items1 = [];
        closure_1_200 = items1;
        tmp11 = items1;
      }
      const tmp13 = closure_1_164(tmp11, first, tmp18);
      const tmp14 = closure_1_193;
      tmp10 = tmp13;
      if (null >= (null >= closure_1_195 ? tmp14.memoizedState : closure_1_195.next)) {
        const alternate = tmp14.alternate;
        if (null < alternate) {
          let tmp16;
          if (null < alternate.memoizedState) {
            tmp16 = closure_1_240;
          }
          tmp15.H = tmp16;
          tmp10 = tmp13;
        }
        tmp16 = closure_1_239;
      }
    }
    const items2 = [, ];
    items2[0] = tmp10;
    items2[1] = memoizedState2;
    return items2;
  }
}
