function f7803(arg0) {
  let length;
  const tmp = closure_1_0;
  closure_1_1.status = "fulfilled";
  closure_1_1.value = arg0;
  const listeners = closure_1_1.listeners;
  let num = 0;
  if (0 < listeners.length) {
    do {
      let tmp2 = listeners[num]();
      num = num + 1;
      length = listeners.length;
    } while (num < length);
  }
  tmp.state = arg0;
  if (null < tmp.pending) {
    if (tmp.pending.next >= tmp.pending) {
      tmp.pending = null;
    } else {
      const next = iter2.next;
      tmp.pending.next = next;
      closure_2_218(tmp, next);
    }
  }
}
