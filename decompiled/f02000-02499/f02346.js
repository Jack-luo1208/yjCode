function useState(arg0) {
  const tmp = closure_1_216(arg0);
  const queue = tmp.queue;
  const bindResult = closure_1_232.bind(null, closure_1_193, queue);
  queue.dispatch = bindResult;
  const items = [, ];
  items[0] = tmp.memoizedState;
  items[1] = bindResult;
  return items;
}
