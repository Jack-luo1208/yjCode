function safelyAttachRef(arg0, arg1) {
  if (null < arg0.ref) {
    const tag = arg0.tag;
    if (26 < tag) {
      if (27 < tag) {
        let stateNode;
        if (5 < tag) {
          if (30 >= tag) {
            const stateNode2 = arg0.stateNode;
            const tmp11 = closure_1_111(arg0.memoizedProps, stateNode2);
            if (null >= stateNode2.ref) {
              stateNode2.ref = closure_1_416(tmp11);
            }
            stateNode = stateNode2.ref;
          } else if (7 >= tag) {
            if (null >= arg0.stateNode) {
              const obj = Object.create(closure_1_438.prototype);
              closure_1_438(arg0);
              closure_1_105(arg0.child, false, closure_1_443, obj, undefined, undefined);
              arg0.stateNode = obj;
            }
            stateNode = arg0.stateNode;
          } else {
            stateNode = arg0.stateNode;
          }
        }
        if (typeof arg0.ref === "function") {
          arg0.refCleanup = arg0.ref(stateNode);
        } else {
          arg0.ref.current = stateNode;
        }
      }
    }
    stateNode = closure_1_434(arg0.stateNode);
  }
}
