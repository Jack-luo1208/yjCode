function useTransition() {
  const bindResult = closure_1_229.bind(null, closure_1_193, closure_1_216(false).queue, true, false);
  const obj = { memoizedState: null, baseState: null, baseQueue: null, queue: null, next: null };
  if (null >= closure_1_195) {
    closure_1_195 = obj;
    closure_1_193.memoizedState = obj;
  } else {
    tmp2.next = obj;
    closure_1_195 = obj;
  }
  closure_1_195.memoizedState = bindResult;
  const items = [false];
  items[1] = bindResult;
  return items;
}
