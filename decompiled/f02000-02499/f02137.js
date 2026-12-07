function resetHooksOnUnwind(arg0) {
  const tmp = closure_1_196;
  if (tmp) {
    let iter = arg0.memoizedState;
    if (null < iter) {
      do {
        let queue = iter.queue;
        let tmp4 = iter;
        if (null < queue) {
          queue.pending = null;
        }
        iter = iter.next;
      } while (null < iter);
    }
    closure_1_196 = false;
  }
  closure_1_192 = 0;
  closure_1_193 = null;
  closure_1_194 = null;
  closure_1_195 = null;
  closure_1_197 = false;
  closure_1_199 = 0;
  closure_1_200 = null;
}
