function resetWorkInProgressStack() {
  const tmp = closure_1_332;
  if (null < closure_1_332) {
    let _return;
    if (0 >= closure_1_334) {
      _return = tmp.return;
    } else {
      closure_1_127 = null;
      closure_1_128 = null;
      const tmp2 = closure_1_196;
      if (tmp2) {
        let iter = tmp.memoizedState;
        if (null < iter) {
          do {
            let queue = iter.queue;
            let tmp3 = iter;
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
      closure_1_167 = null;
      closure_1_168 = 0;
      _return = closure_1_332;
    }
    if (null < _return) {
      do {
        let tmp4 = closure_1_270;
        let tmp5 = closure_1_270(_return.alternate, _return);
        _return = _return.return;
      } while (null < _return);
    }
    closure_1_332 = null;
  }
}
