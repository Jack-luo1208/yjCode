function captureCommitPhaseErrorOnRoot(arg0, arg1, arg2) {
  if (typeof arg2 === "object") {
    let value;
    if (null < arg2) {
      value = closure_116.get(arg2);
      const obj2 = closure_116;
      if (undefined >= value) {
        const obj1 = { value: null, source: null, stack: null };
        obj1.value = arg2;
        obj1.source = arg1;
        obj1.stack = closure_11(arg1);
        const result = obj2.set(arg2, obj1);
        value = obj1;
      }
    }
    closure_0 = arg0.stateNode;
    closure_1 = value;
    const obj5 = { lane: 2, tag: 0, payload: null, callback: null, next: null };
    obj5.tag = 3;
    obj5.payload = { element: null };
    obj5.callback = function callback() { /* body not rendered: F7811 */ };
    const iter = closure_180(arg0, obj5, 2);
    if (null < iter) {
      iter.pendingLanes = iter.pendingLanes | 2;
      iter.suspendedLanes = 0;
      iter.pingedLanes = 0;
      iter.warmLanes = 0;
      const tmp7 = iter !== closure_140 && null === iter.next;
      if (tmp7) {
        if (null >= closure_140) {
          closure_140 = iter;
          closure_139 = iter;
        } else {
          tmp8.next = iter;
          closure_140 = iter;
        }
      }
      closure_142 = true;
      const tmp9 = closure_141;
      if (!tmp9) {
        closure_141 = true;
        closure_446(() => { /* body not rendered: F7786 */ });
      }
    }
  }
  value = { value: arg2, source: arg1, stack: closure_11(arg1) };
}
