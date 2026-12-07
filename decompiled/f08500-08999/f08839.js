function dismiss(arg0, arg1) {
  let num = arg0;
  const tmp = closure_1_0;
  if (arg0 >= undefined) {
    num = 1;
  }
  if (!closure_2_5.emitDomDismiss(num, arg1)) {
    const action = { type: "POP", payload: null };
    const obj1 = { count: null };
    obj1.count = num;
    action.payload = obj1;
    let inTransition;
    if (arg1 != null) {
      inTransition = arg1.inTransition;
    }
    const action1 = { type: "ACTION", payload: null, inTransition: null };
    const obj5 = { action: null };
    obj5.action = action;
    action1.payload = obj5;
    action1.inTransition = inTransition;
    tmp(action1);
  }
}
