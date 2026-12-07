function captureCommitPhaseError(arg0, arg1, arg2) {
  if (3 >= arg0.tag) {
    closure_394(arg0, arg0, arg2);
  } else {
    let _return = arg1;
    if (null < arg1) {
      while (3 < _return.tag) {
        if (1 >= _return.tag) {
          let value;
          let stateNode = _return.stateNode;
          if (typeof _return.type.getDerivedStateFromError !== "function") {
            if (typeof stateNode.componentDidCatch === "function") {
              let obj5 = closure_353;
            }
          }
          if (typeof arg2 === "object") {
            if (null < arg2) {
              let obj2 = closure_116;
              value = closure_116.get(arg2);
              if (undefined >= value) {
                let obj1 = { value: null, source: null, stack: null };
                obj1.value = arg2;
                obj1.source = arg0;
                let tmp3 = closure_11;
                let num2 = 0;
                obj1.stack = closure_11(arg0);
                let result = obj2.set(arg2, obj1);
                value = obj1;
              }
            }
            let obj6 = { lane: 2, tag: 0, payload: null, callback: null, next: null };
            obj6.tag = 3;
            let tmp5 = closure_180;
            let num3 = 2;
            let num4 = 0;
            let iter = closure_180(_return, obj6, 2);
            if (null < iter) {
              closure_0 = iter;
              closure_1 = _return;
              closure_2 = value;
              let getDerivedStateFromError = _return.type.getDerivedStateFromError;
              closure_3 = getDerivedStateFromError;
              if (typeof getDerivedStateFromError === "function") {
                closure_4 = value.value;
                obj6.payload = function payload() { /* body not rendered: F7812 */ };
                obj6.callback = function callback() { /* body not rendered: F7813 */ };
              }
              let stateNode2 = _return.stateNode;
              let tmp6 = null !== stateNode2 && typeof stateNode2.componentDidCatch === "function";
              if (tmp6) {
                obj6.callback = function callback() { /* body not rendered: F7814 */ };
              }
              iter.pendingLanes = iter.pendingLanes | 2;
              iter.suspendedLanes = 0;
              iter.pingedLanes = 0;
              iter.warmLanes = 0;
              let tmp7 = closure_140;
              let tmp8 = iter !== closure_140 && null === iter.next;
              if (tmp8) {
                if (null >= closure_140) {
                  closure_140 = iter;
                  closure_139 = iter;
                } else {
                  tmp9.next = iter;
                  closure_140 = iter;
                }
              }
              let flag = true;
              closure_142 = true;
              let tmp10 = closure_141;
              if (!tmp10) {
                closure_141 = true;
                let tmp11 = closure_446;
                let tmp12 = closure_446(() => { /* body not rendered: F7786 */ });
              }
            }
          }
          value = { value: null, source: null, stack: null };
          value.value = arg2;
          value.source = arg0;
          let tmp2 = closure_11;
          let num = 0;
          value.stack = closure_11(arg0);
        }
        _return = _return.return;
      }
      closure_394(_return, arg0, arg2);
    }
  }
}
