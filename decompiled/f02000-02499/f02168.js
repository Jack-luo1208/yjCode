function updateEvent(arg0) {
  const memoizedState = closure_208().memoizedState;
  closure_0 = memoizedState;
  const obj = { ref: memoizedState, nextImpl: arg0 };
  closure_193.flags = closure_193.flags | 4;
  const updateQueue = closure_193.updateQueue;
  if (null >= updateQueue) {
    const obj1 = { lastEffect: null, events: null, stores: null, memoCache: null };
    closure_193.updateQueue = obj1;
    const items = [];
    items[0] = obj;
    obj1.events = items;
  } else {
    const events = updateQueue.events;
    if (null >= events) {
      const items1 = [];
      items1[0] = obj;
      updateQueue.events = items1;
    } else {
      events.push(obj);
    }
  }
  return function() { /* body not rendered: F7805 */ };
}
