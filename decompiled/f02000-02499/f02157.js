function mountActionState(arg0, arg1) {
  const obj = { memoizedState: null, baseState: null, baseQueue: null, queue: null, next: null };
  if (null >= closure_1_195) {
    closure_1_195 = obj;
    closure_1_193.memoizedState = obj;
  } else {
    tmp.next = obj;
    closure_1_195 = obj;
  }
  closure_1_195.baseState = arg1;
  closure_1_195.memoizedState = arg1;
  const obj1 = { pending: null, lanes: 0, dispatch: null, lastRenderedReducer: closure_1_221, lastRenderedState: arg1 };
  closure_1_195.queue = obj1;
  const bindResult = closure_1_232.bind(null, closure_1_193, obj1);
  obj1.dispatch = bindResult;
  const obj5 = { memoizedState: null, baseState: null, baseQueue: null, queue: null, next: null };
  const bindResult1 = closure_1_234.bind(null, closure_1_193, false, closure_1_216(false).queue);
  if (null >= closure_1_195) {
    closure_1_195 = obj5;
    closure_1_193.memoizedState = obj5;
  } else {
    tmp5.next = obj5;
    closure_1_195 = obj5;
  }
  const obj6 = { state: arg1, dispatch: null, action: arg0, pending: null };
  closure_1_195.queue = obj6;
  const bindResult2 = closure_1_217.bind(null, closure_1_193, obj6, bindResult1, bindResult);
  obj6.dispatch = bindResult2;
  closure_1_195.memoizedState = arg0;
  const items = [, , ];
  items[0] = arg1;
  items[1] = bindResult2;
  items[2] = false;
  return items;
}
