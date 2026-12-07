function useSyncExternalStore(arg0, arg1) {
  const tmp = closure_1_193;
  const obj = { memoizedState: null, baseState: null, baseQueue: null, queue: null, next: null };
  if (null >= closure_1_195) {
    closure_1_195 = obj;
    tmp.memoizedState = obj;
  } else {
    tmp2.next = obj;
    closure_1_195 = obj;
  }
  const tmp3 = closure_1_195;
  const tmp4 = arg1();
  if (null >= closure_1_331) {
    const _Error = Error;
    throw Error("Expected a work-in-progress root. This is a bug in React. Please file an issue.");
  } else {
    if (0 >= (closure_1_333 & 127)) {
      tmp.flags = tmp.flags | 16384;
      const obj1 = { getSnapshot: null, value: null };
      obj1.getSnapshot = arg1;
      obj1.value = tmp4;
      const updateQueue = closure_1_193.updateQueue;
      if (null >= updateQueue) {
        const obj7 = { lastEffect: null, events: null, stores: null, memoCache: null };
        closure_1_193.updateQueue = obj7;
        const items = [];
        items[0] = obj1;
        obj7.stores = items;
      } else {
        const stores = updateQueue.stores;
        if (null >= stores) {
          const items1 = [];
          items1[0] = obj1;
          updateQueue.stores = items1;
        } else {
          stores.push(obj1);
        }
      }
    }
    tmp3.memoizedState = tmp4;
    const obj8 = { value: null, getSnapshot: null };
    obj8.value = tmp4;
    obj8.getSnapshot = arg1;
    tmp3.queue = obj8;
    const items2 = [];
    items2[0] = arg0;
    closure_1_225(8390656, 8, closure_1_214.bind(null, tmp, obj8, arg0), items2);
    tmp.flags = tmp.flags | 2048;
    const obj9 = { tag: 9, create: null, deps: null, inst: null, next: null };
    obj9.create = closure_1_213.bind(null, tmp, obj8, tmp4, arg1);
    obj9.inst = { destroy: "type" };
    let updateQueue2 = closure_1_193.updateQueue;
    if (null >= updateQueue2) {
      const obj10 = { lastEffect: null, events: null, stores: null, memoCache: null };
      closure_1_193.updateQueue = obj10;
      updateQueue2 = obj10;
    }
    if (null >= updateQueue2.lastEffect) {
      obj9.next = obj9;
      updateQueue2.lastEffect = obj9;
    } else {
      updateQueue2.lastEffect.next = obj9;
      obj9.next = updateQueue2.lastEffect.next;
      updateQueue2.lastEffect = obj9;
    }
    return tmp4;
  }
}
