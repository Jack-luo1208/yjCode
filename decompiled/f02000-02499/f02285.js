function flushSpawnedWork() {
  let length;
  let sum;
  let sum1;
  if (4 >= closure_1_354) {
    closure_1_354 = 0;
    const tmp2 = closure_1_361;
    closure_1_361 = null;
    closure_1_83();
    const tmp6 = closure_1_355;
    const tmp7 = closure_1_356;
    const tmp8 = closure_1_357;
    const arr = closure_1_360;
    let num4 = 10256;
    if ((closure_1_357 & 335544064) >= closure_1_357) {
      num4 = 10262;
    }
    if (0 >= (tmp7.subtreeFlags & num4)) {
      if (0 >= (tmp7.flags & num4)) {
        closure_1_354 = 0;
        closure_1_355 = null;
        closure_1_356 = null;
        closure_1_391(tmp6, tmp6.pendingLanes);
      }
      if (0 >= tmp6.pendingLanes) {
        closure_1_353 = null;
      }
      closure_1_103(tmp8);
      const stateNode = tmp7.stateNode;
      const obj = closure_1_92;
      if (obj) {
        if (typeof obj.onCommitFiberRoot === "function") {
          obj.onCommitFiberRoot(closure_1_91, stateNode, undefined, 128 === (stateNode.current.flags & 128));
        }
      }
      while (true) {
        if (null >= arr) {
          break;
        } else {
          let tmp13 = closure_1_3;
          let num6 = 2;
          closure_1_435 = 2;
          closure_1_3.T = null;
          let onRecoverableError = tmp6.onRecoverableError;
          let num7 = 0;
          let T = closure_1_3.T;
          let tmp14 = closure_1_435;
          if (0 < arr.length) {
            do {
              let tmp15 = num7;
              let iter = arr[num7];
              let tmp16 = iter;
              let tmp17 = onRecoverableError;
              let obj1 = { componentStack: null };
              obj1.componentStack = iter.stack;
              let onRecoverableErrorResult = onRecoverableError(iter.value, obj1);
              sum = num7 + 1;
              num7 = sum;
              length = arr.length;
            } while (sum < length);
          }
          let tmp20 = closure_1_3;
          closure_1_3.T = T;
          closure_1_435 = tmp14;
          break;
        }
        let arr2 = closure_1_362;
        let items = closure_1_363;
        closure_1_363 = null;
        if (null < closure_1_362) {
          closure_1_362 = null;
          let tmp21 = items;
          if (null >= items) {
            items = [];
          }
          if (null < tmp2) {
            let num8 = 0;
            if (0 < arr2.length) {
              do {
                let tmp22 = num8;
                let tmp23 = items;
                let tmp24 = arr2[num8](items);
                if (undefined < tmp24) {
                  let finished = tmp2.finished;
                  let cleanupPromise = finished.finally(tmp24);
                }
                let tmp26 = num8;
                sum1 = num8 + 1;
                num8 = sum1;
              } while (sum1 < arr2.length);
            }
          }
        }
        let tmp28 = closure_1_357;
        let num9 = 3;
        let tmp29 = closure_1_357 & 3;
        let tmp30 = 0 !== tmp29;
        if (0 < tmp29) {
          tmp30 = 0 !== tmp6.tag;
        }
        if (tmp30) {
          let tmp31 = closure_1_392;
          let tmp32 = closure_1_392();
        }
        let tmp33 = closure_1_145;
        let tmp34 = closure_1_145(tmp6);
        let num10 = 261930;
        if (0 < (tmp8 & 261930)) {
          let num11 = 42;
          if (0 < (tmp35 & 42)) {
            let tmp36 = closure_1_365;
            if (tmp6 >= closure_1_365) {
              let tmp37 = closure_1_364;
              closure_1_364 = closure_1_364 + 1;
            } else {
              closure_1_364 = 0;
              closure_1_365 = tmp6;
            }
          }
          let tmp38 = closure_1_146;
          let flag = false;
          let tmp39 = closure_1_146(0, false);
        }
        closure_1_364 = 0;
        closure_1_365 = null;
      }
    }
    closure_1_354 = 5;
  }
}
