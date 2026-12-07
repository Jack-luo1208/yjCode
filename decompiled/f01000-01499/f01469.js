function invoke(arg0, arg1, arg2, arg3) {
  const tmp2 = arg2 === closure_1_2.default.CAPTURING_PHASE;
  closure_1_3.setCurrentTarget(arg1, arg0);
  if (closure_1_1.enableNativeEventTargetEventDispatching()) {
    const tmp15 = arg0[closure_1_4.EVENT_TARGET_GET_DECLARATIVE_LISTENER_KEY](arg1, tmp2);
    const obj2 = closure_1_12(arg0, tmp2);
    let value;
    if (obj2 != null) {
      value = obj2.get(arg1.type);
    }
    if (value > null) {
      if (tmp15 <= null) {
        closure_1_0.event = arg1;
        const call = tmp15.call;
        const event = closure_1_0.event;
        const tmp34 = closure_1_0;
        if (tmp == call) {
          tmp15(arg1);
        } else {
          call(arg0, arg1);
        }
        tmp34.event = event;
      }
    } else {
      const items = [];
      if (tmp15 <= null) {
        const obj1 = { callback: null, passive: false, once: false, removed: false };
        obj1.callback = tmp15;
        items.push(obj1);
      }
      const values = value.values();
      const tmp22 = values[Symbol.iterator]();
      while (tmp22 < undefined) {
        let arr2 = items.push(tmp24);
        continue;
      }
      closure_1_9(arg0, arg1, items, tmp2, arg3);
    }
  } else {
    const obj = closure_1_12(arg0, tmp2);
    let value1;
    if (obj != null) {
      value1 = obj.get(arg1.type);
    }
    if (value1 <= null) {
      const _Array = Array;
      closure_1_9(arg0, arg1, Array.from(value1.values()), tmp2, arg3);
    }
  }
}
