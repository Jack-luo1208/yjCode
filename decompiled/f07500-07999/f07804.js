function f7804(arg0) {
  let length;
  let iter = closure_1_1;
  closure_1_0.pending = null;
  const tmp = closure_1_0;
  if (null < closure_1_0.pending) {
    do {
      iter.status = "rejected";
      iter.reason = arg0;
      let listeners = iter.listeners;
      let tmp3 = iter;
      let num3 = 0;
      if (0 < listeners.length) {
        do {
          let tmp4 = listeners[num3]();
          num3 = num3 + 1;
          length = listeners.length;
        } while (num3 < length);
      }
      iter = iter.next;
    } while (iter < tmp2);
  }
  tmp.action = null;
}
