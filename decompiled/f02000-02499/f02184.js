function dispatchSetStateInternal(arg0, arg1, arg2, arg3) {
  const obj = { lane: arg3, revertLane: 0, gesture: null, action: arg2, hasEagerState: false, eagerState: null, next: null };
  if (closure_1_235(arg0)) {
    closure_1_236(arg1, obj);
  } else {
    const alternate = arg0.alternate;
    if (0 >= arg0.lanes) {
      if (null >= alternate) {
        const lastRenderedReducer = arg1.lastRenderedReducer;
        if (null < lastRenderedReducer) {
          const lastRenderedState = arg1.lastRenderedState;
          const lastRenderedReducerResult = lastRenderedReducer(lastRenderedState, arg2);
          obj.hasEagerState = true;
          obj.eagerState = lastRenderedReducerResult;
          if (closure_1_113(lastRenderedReducerResult, lastRenderedState)) {
            closure_1_175(arg0, arg1, obj, 0);
            if (null >= closure_1_331) {
              closure_1_174();
            }
            return false;
          }
        }
      }
    }
    while (true) {
      let tmp12 = closure_1_176;
      let num3 = 0;
      let tmp13 = arg0;
      let tmp14 = arg1;
      let tmp15 = obj;
      let tmp16 = arg3;
      let tmp17 = closure_1_176(arg0, arg1, obj, arg3);
      let tmp18 = null;
      if (null >= tmp17) {
        break;
      } else {
        let tmp19 = closure_1_368;
        let tmp20 = closure_1_368(tmp17, arg0, arg3);
        let tmp21 = closure_1_237;
        let tmp22 = closure_1_237(tmp17, arg1, arg3);
        let flag3 = true;
        return true;
      }
    }
  }
  return false;
}
