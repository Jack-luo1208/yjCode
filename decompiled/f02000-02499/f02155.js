function onActionError(arg0, arg1, arg2) {
  let length;
  arg0.pending = null;
  if (null < arg0.pending) {
    let iter = arg1;
    do {
      iter.status = "rejected";
      iter.reason = arg2;
      let listeners = iter.listeners;
      let tmp2 = iter;
      let num3 = 0;
      if (0 < listeners.length) {
        do {
          let tmp3 = listeners[num3]();
          num3 = num3 + 1;
          length = listeners.length;
        } while (num3 < length);
      }
      iter = iter.next;
    } while (iter < tmp);
  }
  arg0.action = null;
}
