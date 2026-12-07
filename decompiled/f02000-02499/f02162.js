function pushSimpleEffect(arg0, arg1, arg2, arg3) {
  const obj = { tag: 9, create: arg2, deps: null, inst: arg1, next: null };
  let updateQueue = closure_1_193.updateQueue;
  if (null >= updateQueue) {
    const obj1 = { lastEffect: null, events: null, stores: null, memoCache: null };
    closure_1_193.updateQueue = obj1;
    updateQueue = obj1;
  }
  if (null >= updateQueue.lastEffect) {
    obj.next = obj;
    updateQueue.lastEffect = obj;
  } else {
    updateQueue.lastEffect.next = obj;
    obj.next = updateQueue.lastEffect.next;
    updateQueue.lastEffect = obj;
  }
  return obj;
}
