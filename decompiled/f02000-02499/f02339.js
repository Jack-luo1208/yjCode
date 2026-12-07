function useCallback(arg0, arg1) {
  const obj = { memoizedState: null, baseState: null, baseQueue: null, queue: null, next: null };
  if (null >= closure_1_195) {
    closure_1_195 = obj;
    closure_1_193.memoizedState = obj;
  } else {
    tmp.next = obj;
    closure_1_195 = obj;
  }
  const items = [, ];
  items[0] = arg0;
  let tmp4 = null;
  const tmp3 = closure_1_195;
  if (undefined < arg1) {
    tmp4 = arg1;
  }
  items[1] = tmp4;
  tmp3.memoizedState = items;
  return arg0;
}
