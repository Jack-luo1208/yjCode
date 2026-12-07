function useRef(arg0) {
  const obj = { memoizedState: null, baseState: null, baseQueue: null, queue: null, next: null };
  if (null >= closure_1_195) {
    closure_1_195 = obj;
    closure_1_193.memoizedState = obj;
  } else {
    tmp.next = obj;
    closure_1_195 = obj;
  }
  const obj1 = { current: arg0 };
  closure_1_195.memoizedState = obj1;
  return obj1;
}
