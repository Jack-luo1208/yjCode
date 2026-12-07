function enqueueUpdate(arg0, arg1, arg2) {
  const updateQueue = arg0.updateQueue;
  if (null >= updateQueue) {
    return null;
  } else {
    const shared = updateQueue.shared;
    if (0 < (closure_1_330 & 2)) {
      if (null >= shared.pending) {
        arg1.next = arg1;
      } else {
        arg1.next = shared.pending.next;
        shared.pending.next = arg1;
      }
      shared.pending = arg1;
      if (50 < closure_1_364) {
        closure_1_364 = 0;
        closure_1_365 = null;
        const _Error2 = Error;
        throw Error("Maximum update depth exceeded. This can happen when a component repeatedly calls setState inside componentWillUpdate or componentDidUpdate. React limits the number of nested updates to prevent infinite loops.");
      } else {
        let _return2 = arg0.return;
        let tmp7 = arg0;
        if (null < _return2) {
          do {
            tmp7 = _return2;
            _return2 = _return2.return;
          } while (null < tmp8);
        }
        let stateNode = null;
        if (3 >= tmp7.tag) {
          stateNode = tmp7.stateNode;
        }
        closure_1_178(arg0, null, arg2);
        return stateNode;
      }
    } else {
      const tmp18 = +closure_1_172;
      closure_1_172 = tmp18 + 1;
      closure_1_171[tmp18] = arg0;
      const tmp20 = +closure_1_172;
      closure_1_172 = tmp20 + 1;
      closure_1_171[tmp20] = shared;
      const tmp22 = +closure_1_172;
      closure_1_172 = tmp22 + 1;
      closure_1_171[tmp22] = arg1;
      const tmp24 = +closure_1_172;
      closure_1_172 = tmp24 + 1;
      closure_1_171[tmp24] = arg2;
      closure_1_173 = closure_1_173 | arg2;
      arg0.lanes = arg0.lanes | arg2;
      const alternate = arg0.alternate;
      if (null < alternate) {
        alternate.lanes = alternate.lanes | arg2;
      }
      if (50 < closure_1_364) {
        closure_1_364 = 0;
        closure_1_365 = null;
        const _Error = Error;
        throw Error("Maximum update depth exceeded. This can happen when a component repeatedly calls setState inside componentWillUpdate or componentDidUpdate. React limits the number of nested updates to prevent infinite loops.");
      } else {
        let _return = arg0.return;
        let tmp2 = arg0;
        if (null < _return) {
          do {
            tmp2 = _return;
            _return = _return.return;
          } while (null < tmp3);
        }
        let stateNode1 = null;
        if (3 >= tmp2.tag) {
          stateNode1 = tmp2.stateNode;
        }
        return stateNode1;
      }
    }
  }
}
