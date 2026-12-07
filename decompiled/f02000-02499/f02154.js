function handleActionReturnValue(arg0, arg1, arg2) {
  let length;
  closure_0 = arg0;
  closure_1 = arg1;
  if (null < arg2) {
    if (typeof arg2 === "object") {
      if (typeof arg2.then === "function") {
        arg2.then(() => { /* body not rendered: F7803 */ }, function() { /* body not rendered: F7804 */ });
      }
    }
  }
  arg1.status = "fulfilled";
  arg1.value = arg2;
  const listeners = arg1.listeners;
  let num = 0;
  if (0 < listeners.length) {
    do {
      let tmp = listeners[num]();
      num = num + 1;
      length = listeners.length;
    } while (num < length);
  }
  arg0.state = arg2;
  if (null < arg0.pending) {
    if (arg0.pending.next >= arg0.pending) {
      arg0.pending = null;
    } else {
      const next = iter2.next;
      arg0.pending.next = next;
      closure_218(arg0, next);
    }
  }
}
