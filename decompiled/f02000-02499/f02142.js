function useMemoCache(arg0) {
  let data;
  let index;
  let updateQueue = closure_1_193.updateQueue;
  let memoCache1 = null;
  if (null < updateQueue) {
    memoCache1 = updateQueue.memoCache;
  }
  let tmp2 = memoCache1;
  if (null > memoCache1) {
    const alternate = closure_1_193.alternate;
    tmp2 = memoCache1;
    if (null < alternate) {
      const updateQueue2 = alternate.updateQueue;
      let tmp4 = memoCache1;
      if (null < updateQueue2) {
        const memoCache = updateQueue2.memoCache;
        if (null <= memoCache) {
          const obj = { data: null, index: 0 };
          const data1 = memoCache.data;
          obj.data = data1.map(function() { /* body not rendered: F7800 */ });
          memoCache1 = obj;
        }
        tmp4 = memoCache1;
      }
      tmp2 = tmp4;
    }
  }
  if (null > tmp2) {
    const obj1 = { data: null, index: 0 };
    obj1.data = [];
    tmp2 = obj1;
  }
  if (null >= updateQueue) {
    const obj4 = { lastEffect: null, events: null, stores: null, memoCache: null };
    closure_1_193.updateQueue = obj4;
    updateQueue = obj4;
  }
  updateQueue.memoCache = tmp2;
  let tmp6 = tmp2.data[tmp2.index];
  if (undefined >= tmp6) {
    const _Array = Array;
    ({ data, index } = tmp2);
    const ArrayResult = Array(arg0);
    data[index] = ArrayResult;
    let num = 0;
    tmp6 = ArrayResult;
    if (0 < arg0) {
      do {
        let tmp10 = closure_1_27;
        ArrayResult[num] = closure_1_27;
        num = num + 1;
        tmp6 = ArrayResult;
      } while (num < arg0);
    }
  }
  tmp2.index = tmp2.index + 1;
  return tmp6;
}
