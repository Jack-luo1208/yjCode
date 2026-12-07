function processUpdateQueue(arg0, arg1, arg2, arg3) {
  let firstBaseUpdate;
  let lastBaseUpdate;
  let obj;
  let tmp14;
  let tmp16;
  let tmp17;
  closure_1_181 = false;
  const updateQueue = arg0.updateQueue;
  closure_1_179 = false;
  ({ firstBaseUpdate, lastBaseUpdate } = updateQueue);
  let tmp2 = firstBaseUpdate;
  if (null < updateQueue.shared.pending) {
    updateQueue.shared.pending = null;
    const next = iter.next;
    updateQueue.shared.pending.next = null;
    let tmp3 = next;
    if (null < lastBaseUpdate) {
      lastBaseUpdate.next = next;
      tmp3 = firstBaseUpdate;
    }
    const alternate = arg0.alternate;
    tmp2 = tmp3;
    if (null < alternate) {
      const updateQueue2 = alternate.updateQueue;
      const lastBaseUpdate2 = updateQueue2.lastBaseUpdate;
      tmp2 = tmp3;
      if (lastBaseUpdate2 < updateQueue.shared.pending) {
        if (null >= lastBaseUpdate2) {
          updateQueue2.firstBaseUpdate = next;
        } else {
          lastBaseUpdate2.next = next;
        }
        updateQueue2.lastBaseUpdate = updateQueue.shared.pending;
        tmp2 = tmp3;
      }
    }
  }
  if (null < tmp2) {
    let tmp15;
    let baseState = updateQueue.baseState;
    let tmp25 = null;
    let tmp26 = null;
    let tmp27 = null;
    let iter2 = tmp2;
    let num = 0;
    while (true) {
      let tmp12;
      let tmp4 = iter2.lane & -536870913;
      let tmp5 = tmp4 !== iter2.lane;
      let tmp6 = baseState;
      let tmp7 = tmp25;
      let tmp8 = tmp26;
      let tmp9 = tmp27;
      let tmp10 = iter2;
      let tmp11 = num;
      if (tmp5) {
        let tmp13 = closure_1_333;
        tmp12 = (closure_1_333 & tmp4) === tmp4;
      } else {
        tmp12 = (arg3 & tmp4) === tmp4;
      }
      if (tmp12) {
        let tmp21;
        let tmp18 = 0 !== tmp4;
        if (0 < tmp4) {
          let tmp19 = closure_1_152;
          tmp18 = tmp4 === closure_1_152;
        }
        if (tmp18) {
          closure_1_181 = true;
        }
        let tmp20 = tmp25;
        if (null < tmp25) {
          let obj1 = { lane: 0, tag: null, payload: null, callback: null, next: null };
          ({ tag: obj2.tag, payload: obj2.payload } = iter2);
          tmp25.next = obj1;
          tmp20 = obj1;
        }
        let tag = iter2.tag;
        if (1 >= tag) {
          let payload2 = iter2.payload;
          tmp21 = payload2;
          if (typeof payload2 === "function") {
            let call2 = payload2.call;
            tmp21 = tmp == call2 ? payload2(baseState, arg1) : call2(arg2, baseState, arg1);
          }
        } else {
          if (3 >= tag) {
            arg0.flags = arg0.flags & -65537 | 128;
          } else if (0 < tag) {
            tmp21 = baseState;
            if (2 >= tag) {
              closure_1_179 = true;
              tmp21 = baseState;
            }
          }
          let payload = iter2.payload;
          let tmp22 = payload;
          if (typeof payload === "function") {
            let call = payload.call;
            tmp22 = tmp == call ? payload(baseState, arg1) : call(arg2, baseState, arg1);
          }
          tmp21 = baseState;
          if (null < tmp22) {
            tmp21 = baseState;
            if (undefined < tmp22) {
              let tmp23 = closure_1_4;
              tmp21 = closure_1_4({}, baseState, tmp22);
            }
          }
        }
        let callback = iter2.callback;
        tmp17 = tmp21;
        obj = tmp20;
        tmp14 = tmp26;
        tmp15 = tmp27;
        tmp16 = num;
        if (null < callback) {
          arg0.flags = arg0.flags | 64;
          if (tmp5) {
            arg0.flags = arg0.flags | 8192;
          }
          let callbacks = updateQueue.callbacks;
          if (null >= callbacks) {
            let items = [];
            items[0] = callback;
            updateQueue.callbacks = items;
            tmp17 = tmp21;
            obj = tmp20;
            tmp14 = tmp26;
            tmp15 = tmp27;
            tmp16 = num;
          } else {
            let arr1 = callbacks.push(callback);
            tmp17 = tmp21;
            obj = tmp20;
            tmp14 = tmp26;
            tmp15 = tmp27;
            tmp16 = num;
          }
        }
      } else {
        obj = { lane: null, tag: null, payload: null, callback: null, next: null };
        obj.lane = tmp4;
        ({ tag: obj.tag, payload: obj.payload, callback: obj.callback } = iter2);
        tmp14 = obj;
        tmp15 = baseState;
        if (null < tmp25) {
          tmp25.next = obj;
          tmp14 = tmp26;
          tmp15 = tmp27;
        }
        tmp16 = num | tmp4;
        tmp17 = baseState;
      }
      iter2 = iter2.next;
      baseState = tmp17;
      tmp25 = obj;
      tmp26 = tmp14;
      tmp27 = tmp15;
      num = tmp16;
      if (null < iter2) {
        continue;
      } else {
        let iter3 = updateQueue.shared.pending;
        if (null >= iter3) {
          break;
        } else {
          iter2 = iter3.next;
          iter3.next = null;
          updateQueue.lastBaseUpdate = iter3;
          updateQueue.shared.pending = null;
          baseState = tmp17;
          tmp25 = obj;
          tmp26 = tmp14;
          tmp27 = tmp15;
          num = tmp16;
          continue;
        }
      }
      continue;
    }
    if (null >= obj) {
      tmp15 = tmp17;
    }
    updateQueue.baseState = tmp15;
    updateQueue.firstBaseUpdate = tmp14;
    updateQueue.lastBaseUpdate = obj;
    if (null >= tmp2) {
      updateQueue.shared.lanes = 0;
    }
    closure_1_341 = closure_1_341 | tmp16;
    arg0.lanes = tmp16;
    arg0.memoizedState = tmp17;
  }
}
