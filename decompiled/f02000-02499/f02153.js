function runActionStateAction(arg0, arg1) {
  let action;
  let payload;
  ({ action, payload } = arg1);
  const state = arg0.state;
  if (arg1.isTransition) {
    const tmp5 = closure_1_3;
    const T = closure_1_3.T;
    let types = null;
    if (null < T) {
      types = tmp6.types;
    }
    const obj = {};
    obj.types = types;
    tmp5.T = obj;
    const actionResult = action(state, payload);
    const S = tmp5.S;
    if (null < S) {
      tmp11(obj, actionResult);
    }
    closure_1_219(arg0, arg1, actionResult);
    while (true) {
      let tmp18 = T;
      let tmp19 = null !== tmp6;
      if (!tmp19) {
        break;
      } else {
        tmp19 = null !== obj.types;
        break;
      }
      if (tmp19) {
        let tmp20 = T;
        tmp6.types = obj.types;
      }
      let tmp21 = T;
      tmp5.T = tmp6;
    }
  } else {
    const actionResult1 = action(state, payload);
    closure_1_219(arg0, arg1, actionResult1);
  }
}
