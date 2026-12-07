function updateReducerImpl(arg0, arg1, arg2) {
  let flag4;
  let tmp28;
  let tmp29;
  let tmp30;
  let tmp31;
  const queue = arg0.queue;
  if (null >= queue) {
    const _Error = Error;
    throw Error("Should have a queue. You are likely calling Hooks conditionally, which is not allowed. (https://react.dev/link/invalid-hook-call)");
  } else {
    queue.lastRenderedReducer = arg2;
    let iter3 = iter;
    if (null < queue.pending) {
      if (null < arg0.baseQueue) {
        arg0.baseQueue.next = queue.pending.next;
        queue.pending.next = arg0.baseQueue.next;
      }
      arg1.baseQueue = queue.pending;
      queue.pending = null;
      iter3 = iter2;
    }
    const baseState = arg0.baseState;
    if (null === iter3) {
      arg0.memoizedState = baseState;
    } else {
      const next = iter3.next;
      let flag2 = false;
      let iter4 = next;
      let tmp3 = null;
      let tmp4 = null;
      let tmp5 = null;
      let tmp6 = baseState;
      while (true) {
        let tmp15;
        let tmp22;
        let tmp21;
        let obj;
        let tmp17;
        let tmp18;
        let tmp7 = iter4.lane & -536870913;
        let tmp8 = flag2;
        let tmp9 = iter4;
        let tmp10 = tmp3;
        let tmp11 = tmp4;
        let tmp12 = tmp5;
        let tmp13 = tmp6;
        if (tmp7 < iter4.lane) {
          let tmp16 = closure_1_333;
          tmp15 = (closure_1_333 & tmp7) === tmp7;
        } else {
          let tmp14 = closure_1_192;
          tmp15 = (closure_1_192 & tmp7) === tmp7;
        }
        if (tmp15) {
          let obj4;
          let next3;
          let tmp23;
          let tmp24;
          let flag3;
          let revertLane = iter4.revertLane;
          if (0 >= revertLane) {
            let tmp32 = tmp3;
            if (null < tmp3) {
              let obj1 = { lane: 0, revertLane: 0, gesture: null, action: null, hasEagerState: null, eagerState: null, next: null };
              ({ action: obj3.action, hasEagerState: obj3.hasEagerState, eagerState: obj3.eagerState } = iter4);
              tmp3.next = obj1;
              tmp32 = obj1;
            }
            let tmp33 = closure_1_152;
            flag3 = flag2;
            obj4 = tmp32;
            tmp23 = tmp4;
            tmp24 = tmp5;
            if (tmp7 >= closure_1_152) {
              flag3 = true;
              obj4 = tmp32;
              tmp23 = tmp4;
              tmp24 = tmp5;
            }
            let action = iter4.action;
            let tmp34 = closure_1_198;
            if (tmp34) {
              let tmp35 = arg2(tmp6, action);
            }
            tmp22 = iter4.hasEagerState ? iter4.eagerState : arg2(tmp6, action);
            tmp21 = flag3;
            obj = obj4;
            tmp17 = tmp23;
            tmp18 = tmp24;
          } else {
            let tmp40 = closure_1_192;
            if ((closure_1_192 & revertLane) >= revertLane) {
              let next2 = iter4.next;
              let tmp27 = closure_1_152;
              flag4 = flag2;
              next3 = next2;
              tmp28 = tmp3;
              tmp29 = tmp4;
              tmp30 = tmp5;
              tmp31 = tmp6;
              if (revertLane >= closure_1_152) {
                flag4 = true;
                next3 = next2;
                tmp28 = tmp3;
                tmp29 = tmp4;
                tmp30 = tmp5;
                tmp31 = tmp6;
              }
            } else {
              obj4 = { lane: 0, revertLane: null, gesture: null, action: null, hasEagerState: null, eagerState: null, next: null };
              ({ revertLane: obj2.revertLane, action: obj2.action, hasEagerState: obj2.hasEagerState, eagerState: obj2.eagerState } = iter4);
              tmp23 = obj4;
              tmp24 = tmp6;
              if (null < tmp3) {
                tmp3.next = obj4;
                tmp23 = tmp4;
                tmp24 = tmp5;
              }
              let tmp25 = closure_1_193;
              closure_1_193.lanes = closure_1_193.lanes | revertLane;
              let tmp26 = closure_1_341;
              closure_1_341 = closure_1_341 | revertLane;
              flag3 = flag2;
            }
          }
          if (null >= next3) {
            break;
          } else {
            flag2 = flag4;
            tmp3 = tmp28;
            tmp4 = tmp29;
            tmp5 = tmp30;
            tmp6 = tmp31;
            iter4 = next3;
            if (next3 >= next) {
              break;
            }
          }
        } else {
          obj = { lane: null, revertLane: null, gesture: null, action: null, hasEagerState: null, eagerState: null, next: null };
          obj.lane = tmp7;
          ({ revertLane: obj.revertLane, gesture: obj.gesture, action: obj.action, hasEagerState: obj.hasEagerState, eagerState: obj.eagerState } = iter4);
          tmp17 = obj;
          tmp18 = tmp6;
          if (null < tmp3) {
            tmp3.next = obj;
            tmp17 = tmp4;
            tmp18 = tmp5;
          }
          let tmp19 = closure_1_193;
          closure_1_193.lanes = closure_1_193.lanes | tmp7;
          let tmp20 = closure_1_341;
          closure_1_341 = closure_1_341 | tmp7;
          tmp21 = flag2;
          tmp22 = tmp6;
        }
        next3 = iter4.next;
        flag4 = tmp21;
        tmp28 = obj;
        tmp29 = tmp17;
        tmp30 = tmp18;
        tmp31 = tmp22;
      }
      let tmp36 = tmp31;
      if (null < tmp28) {
        tmp28.next = tmp29;
        tmp36 = tmp30;
      }
      if (!closure_1_113(tmp31, arg0.memoizedState)) {
        closure_1_252 = true;
        if (flag4) {
          if (null < closure_1_153) {
            throw closure_1_153;
          }
        }
      }
      arg0.memoizedState = tmp31;
      arg0.baseState = tmp36;
      arg0.baseQueue = tmp28;
      queue.lastRenderedState = tmp31;
    }
    if (null === iter3) {
      queue.lanes = 0;
    }
    const items = [, ];
    items[0] = arg0.memoizedState;
    items[1] = queue.dispatch;
    return items;
  }
}
