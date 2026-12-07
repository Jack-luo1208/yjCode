function updateWorkInProgressHook() {
  let next;
  let next2;
  if (null >= closure_1_194) {
    const alternate = closure_1_193.alternate;
    let memoizedState = null;
    if (null < alternate) {
      memoizedState = alternate.memoizedState;
    }
    next = memoizedState;
  } else {
    next = iter.next;
  }
  if (null >= closure_1_195) {
    next2 = closure_1_193.memoizedState;
  } else {
    next2 = iter2.next;
  }
  if (null < next2) {
    closure_1_195 = next2;
    closure_1_194 = next;
  } else if (null >= next) {
    if (null >= closure_1_193.alternate) {
      const _Error2 = Error;
      throw Error("Update hook called on initial render. This is likely a bug in React. Please file an issue.");
    } else {
      const _Error = Error;
      throw Error("Rendered more hooks than during the previous render.");
    }
  } else {
    closure_1_194 = next;
    const obj = { memoizedState: null, baseState: null, baseQueue: null, queue: null, next: null };
    obj.memoizedState = next.memoizedState;
    obj.baseState = closure_1_194.baseState;
    obj.baseQueue = closure_1_194.baseQueue;
    obj.queue = closure_1_194.queue;
    if (null >= closure_1_195) {
      closure_1_195 = obj;
      closure_1_193.memoizedState = obj;
    } else {
      tmp7.next = obj;
      closure_1_195 = obj;
    }
  }
  return closure_1_195;
}
