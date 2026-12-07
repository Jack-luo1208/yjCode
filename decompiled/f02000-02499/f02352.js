function useCacheRefresh() {
  const obj = { memoizedState: null, baseState: null, baseQueue: null, queue: null, next: null };
  if (null >= closure_1_195) {
    closure_1_195 = obj;
    closure_1_193.memoizedState = obj;
  } else {
    tmp.next = obj;
    closure_1_195 = obj;
  }
  const bindResult = closure_1_230.bind(null, closure_1_193);
  closure_1_195.memoizedState = bindResult;
  return bindResult;
}
