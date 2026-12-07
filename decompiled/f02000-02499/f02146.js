function rerenderReducer(arg0) {
  let tmp2;
  const tmp = closure_1_208();
  const queue = tmp.queue;
  if (null >= queue) {
    const _Error = Error;
    throw Error("Should have a queue. You are likely calling Hooks conditionally, which is not allowed. (https://react.dev/link/invalid-hook-call)");
  } else {
    queue.lastRenderedReducer = arg0;
    let memoizedState = tmp.memoizedState;
    let tmp4 = memoizedState;
    const dispatch = queue.dispatch;
    if (null < queue.pending) {
      queue.pending = null;
      const next = iter2.next;
      let iter = next;
      do {
        tmp2 = arg0(memoizedState, iter.action);
        iter = iter.next;
        memoizedState = tmp2;
      } while (iter < next);
      if (!closure_1_113(tmp2, tmp.memoizedState)) {
        closure_1_252 = true;
      }
      tmp.memoizedState = tmp2;
      if (null >= tmp.baseQueue) {
        tmp.baseState = tmp2;
      }
      queue.lastRenderedState = tmp2;
      tmp4 = tmp2;
    }
    const items = [, ];
    items[0] = tmp4;
    items[1] = dispatch;
    return items;
  }
}
