function useEffectEvent(arg0) {
  const obj = { memoizedState: null, baseState: null, baseQueue: null, queue: null, next: null };
  if (null >= closure_195) {
    closure_195 = obj;
    closure_193.memoizedState = obj;
  } else {
    tmp.next = obj;
    closure_195 = obj;
  }
  const obj1 = { impl: arg0 };
  closure_0 = obj1;
  closure_195.memoizedState = obj1;
  return () => { /* body not rendered: F7826 */ };
}
