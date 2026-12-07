function dispatch(arg0, arg1, arg2) {
  closure_1_14(arg1, true);
  const arr = closure_1_7(arg0, arg1);
  closure_1_3.setComposedPath(arg1, arr);
  closure_1_3.setTarget(arg1, arg0);
  let obj = null;
  if (arg2) {
    obj = { hasError: false, error: "Array" };
  }
  let diff = arr.length - 1;
  if (0 <= diff) {
    const tmp5 = closure_1_3;
    const tmp6 = closure_1_3;
    while (!closure_1_3.getStopPropagationFlag(arg1)) {
      let tmp11;
      let CAPTURING_PHASE;
      let tmp8 = arr[diff];
      let tmp9 = tmp5;
      let setEventPhase = tmp6.setEventPhase;
      if (tmp8 >= arg0) {
        let tmp12 = closure_1_2;
        tmp11 = closure_1_2;
        CAPTURING_PHASE = closure_1_2.default.AT_TARGET;
      } else {
        let tmp10 = closure_1_2;
        tmp11 = closure_1_2;
        CAPTURING_PHASE = closure_1_2.default.CAPTURING_PHASE;
      }
      let setEventPhaseResult = setEventPhase(arg1, CAPTURING_PHASE);
      let tmp14 = closure_1_8;
      let tmp15 = tmp11;
      let num = 0;
      let tmp16 = tmp8;
      let tmp17 = arg1;
      let tmp18 = obj;
      let tmp19 = closure_1_8(tmp8, arg1, tmp11.default.CAPTURING_PHASE, obj);
      diff = diff - 1;
      if (0 > diff) {
        break;
      }
    }
  }
  const iter = arr[Symbol.iterator]();
  const nextResult = iter.next();
  while (iter < undefined) {
    let tmp47 = nextResult;
    let tmp48 = closure_1_3;
    let tmp49 = closure_1_3;
    if (closure_1_3.getStopPropagationFlag(arg1)) {
      let tmp35 = iter;
      iter.return();
      break;
    } else {
      let tmp26;
      let BUBBLING_PHASE;
      if (!arg1.bubbles) {
        let tmp21 = nextResult;
        if (tmp47 < arg0) {
          let tmp22 = iter;
          iter.return();
          break;
        }
        break;
      }
      let tmp23 = tmp48;
      let tmp24 = nextResult;
      let setEventPhase2 = tmp49.setEventPhase;
      if (tmp47 >= arg0) {
        let tmp27 = closure_1_2;
        tmp26 = closure_1_2;
        BUBBLING_PHASE = closure_1_2.default.AT_TARGET;
      } else {
        let tmp25 = closure_1_2;
        tmp26 = closure_1_2;
        BUBBLING_PHASE = closure_1_2.default.BUBBLING_PHASE;
      }
      let setEventPhase2Result = setEventPhase2(arg1, BUBBLING_PHASE);
      let tmp29 = closure_1_8;
      let tmp30 = nextResult;
      let tmp31 = tmp26;
      let num2 = 0;
      let tmp32 = arg1;
      let tmp33 = obj;
      let tmp34 = closure_1_8(tmp47, arg1, tmp26.default.BUBBLING_PHASE, obj);
      continue;
    }
    let tmp36 = closure_1_3;
    let tmp37 = closure_1_3;
    let tmp38 = closure_1_2;
    let tmp39 = closure_1_2;
    let setEventPhaseResult1 = closure_1_3.setEventPhase(arg1, closure_1_2.default.NONE);
    let setCurrentTargetResult = closure_1_3.setCurrentTarget(arg1, null);
    let setComposedPathResult1 = closure_1_3.setComposedPath(arg1, []);
    let tmp43 = closure_1_14;
    let flag = false;
    let tmp44 = closure_1_14(arg1, false);
    let result = closure_1_3.setStopImmediatePropagationFlag(arg1, false);
    let result1 = closure_1_3.setStopPropagationFlag(arg1, false);
    if (obj <= null) {
      if (obj.hasError) {
        throw obj.error;
      }
    }
  }
}
