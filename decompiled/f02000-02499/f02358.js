function useState() {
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
    return items;
  }
}
