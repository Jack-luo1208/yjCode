function dismissAll(arg0) {
  const tmp = closure_1_0;
  if (!closure_2_5.emitDomDismissAll(arg0)) {
    let inTransition;
    if (arg0 != null) {
      inTransition = arg0.inTransition;
    }
    const action = { type: "ACTION", payload: null, inTransition: null };
    const obj1 = { action: null };
    obj1.action = { type: "POP_TO_TOP" };
    action.payload = obj1;
    action.inTransition = inTransition;
    tmp(action);
  }
}
