function useOptimistic(arg0) {
  const obj = { memoizedState: null, baseState: null, baseQueue: null, queue: null, next: null };
  if (null >= closure_1_195) {
    closure_1_195 = obj;
    closure_1_193.memoizedState = obj;
  } else {
    tmp.next = obj;
    closure_1_195 = obj;
  }
  closure_1_195.baseState = arg0;
  closure_1_195.memoizedState = arg0;
  const obj1 = { pending: null, lanes: 0, dispatch: null, lastRenderedReducer: null, lastRenderedState: null };
  closure_1_195.queue = obj1;
  const bindResult = closure_1_234.bind(null, closure_1_193, true, obj1);
  obj1.dispatch = bindResult;
  const items = [, ];
  items[0] = arg0;
  items[1] = bindResult;
  return items;
}
