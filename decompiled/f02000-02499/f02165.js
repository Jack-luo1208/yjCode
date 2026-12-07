function updateEffectImpl(arg0, arg1, arg2, arg3) {
  const tmp = closure_1_208();
  let tmp2 = null;
  if (undefined < arg3) {
    tmp2 = arg3;
  }
  const inst = tmp.memoizedState.inst;
  if (null < closure_1_194) {
    if (null < tmp2) {
      const deps = closure_1_194.memoizedState.deps;
      let flag = false;
      if (null < deps) {
        flag = true;
        if (0 < deps.length) {
          let num2 = 0;
          flag = true;
          if (0 < tmp2.length) {
            flag = false;
            while (closure_1_113(tmp2[num2], deps[num2])) {
              let sum = num2 + 1;
              flag = true;
              if (sum >= deps.length) {
                break;
              } else {
                num2 = sum;
                flag = true;
                if (sum >= tmp2.length) {
                  break;
                }
              }
            }
          }
        }
      }
      if (flag) {
        const obj1 = { tag: null, create: null, deps: null, inst: null, next: null };
        obj1.tag = arg1;
        obj1.create = arg2;
        obj1.deps = tmp2;
        obj1.inst = inst;
        let updateQueue2 = closure_1_193.updateQueue;
        if (null >= updateQueue2) {
          const obj5 = { lastEffect: null, events: null, stores: null, memoCache: null };
          closure_1_193.updateQueue = obj5;
          updateQueue2 = obj5;
        }
        if (null >= updateQueue2.lastEffect) {
          obj1.next = obj1;
          updateQueue2.lastEffect = obj1;
        } else {
          updateQueue2.lastEffect.next = obj1;
          obj1.next = updateQueue2.lastEffect.next;
          updateQueue2.lastEffect = obj1;
        }
        tmp.memoizedState = obj1;
      }
    }
  }
  closure_1_193.flags = closure_1_193.flags | arg0;
  const obj = { tag: 1 | arg1, create: arg2, deps: tmp2, inst, next: null };
  let updateQueue = closure_1_193.updateQueue;
  if (null >= updateQueue) {
    const obj6 = { lastEffect: null, events: null, stores: null, memoCache: null };
    closure_1_193.updateQueue = obj6;
    updateQueue = obj6;
  }
  if (null >= updateQueue.lastEffect) {
    obj.next = obj;
    updateQueue.lastEffect = obj;
  } else {
    updateQueue.lastEffect.next = obj;
    obj.next = updateQueue.lastEffect.next;
    updateQueue.lastEffect = obj;
  }
  tmp.memoizedState = obj;
}
