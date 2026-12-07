function updateSyncExternalStore(arg0, arg1) {
  const tmp = closure_1_193;
  const tmp2 = closure_1_208();
  const tmp3 = arg1();
  let tmp5 = closure_1_194;
  const tmp4 = closure_1_113;
  if (!closure_1_194) {
    tmp5 = tmp2;
  }
  const tmp7 = !tmp4(tmp5.memoizedState, tmp3);
  if (tmp7) {
    tmp2.memoizedState = tmp3;
    closure_1_252 = true;
  }
  const queue = tmp2.queue;
  const items = [];
  items[0] = arg0;
  let num = 8;
  closure_1_226(2048, 8, closure_1_214.bind(null, tmp, queue, arg0), items);
  let tmp9 = queue.getSnapshot !== arg1 || tmp7;
  if (!tmp9) {
    let tmp10 = null !== closure_1_195;
    if (tmp10) {
      tmp10 = 0 !== (closure_1_195.memoizedState.tag & 1);
    }
    tmp9 = tmp10;
  }
  if (tmp9) {
    num = 9;
  }
  const obj = { tag: num, create: closure_1_213.bind(null, tmp, queue, tmp3, arg1), deps: null, inst: { destroy: "type" }, next: null };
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
  if (tmp9) {
    tmp.flags = tmp.flags | 2048;
    if (null >= closure_1_331) {
      const _Error = Error;
      throw Error("Expected a work-in-progress root. This is a bug in React. Please file an issue.");
    } else if (0 >= (closure_1_192 & 127)) {
      tmp.flags = tmp.flags | 16384;
      const obj5 = { getSnapshot: null, value: null };
      obj5.getSnapshot = arg1;
      obj5.value = tmp3;
      const updateQueue2 = closure_1_193.updateQueue;
      if (null >= updateQueue2) {
        const obj6 = { lastEffect: null, events: null, stores: null, memoCache: null };
        closure_1_193.updateQueue = obj6;
        const items1 = [];
        items1[0] = obj5;
        obj6.stores = items1;
      } else {
        const stores = updateQueue2.stores;
        if (null >= stores) {
          const items2 = [];
          items2[0] = obj5;
          updateQueue2.stores = items2;
        } else {
          stores.push(obj5);
        }
      }
    }
  }
  return tmp3;
}
