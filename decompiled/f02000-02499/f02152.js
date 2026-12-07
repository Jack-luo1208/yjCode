function dispatchActionState(arg0, arg1, arg2, arg3, arg4) {
  const alternate = arg0.alternate;
  let tmp2 = arg0 === closure_1_193;
  if (!tmp2) {
    tmp2 = null !== alternate && alternate === tmp;
    const tmp4 = null !== alternate && alternate === tmp;
  }
  if (tmp2) {
    const _Error = Error;
    throw Error("Cannot update action state while rendering.");
  } else {
    const action = arg1.action;
    if (null < action) {
      const obj = { payload: null, action: null, next: null, isTransition: true, status: "pending", value: null, reason: null, listeners: null, then: null };
      obj.payload = arg4;
      obj.action = action;
      obj.listeners = [];
      obj.then = function then() { /* body not rendered: F7802 */ };
      closure_129_0 = obj;
      if (null < closure_1_3.T) {
        arg2(true);
      } else {
        obj.isTransition = false;
      }
      arg3(obj);
      if (null >= arg1.pending) {
        arg1.pending = obj;
        obj.next = obj;
        closure_1_218(arg1, obj);
      } else {
        obj.next = arg1.pending.next;
        arg1.pending.next = obj;
        arg1.pending = obj;
      }
    }
  }
}
