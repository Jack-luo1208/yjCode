function enqueueConcurrentRenderForLane(arg0, arg1) {
  let tmp = arg0;
  const tmp2 = +closure_1_172;
  closure_1_172 = tmp2 + 1;
  closure_1_171[tmp2] = arg0;
  const tmp3 = +closure_1_172;
  closure_1_172 = tmp3 + 1;
  closure_1_171[tmp3] = null;
  const tmp4 = +closure_1_172;
  closure_1_172 = tmp4 + 1;
  closure_1_171[tmp4] = null;
  const tmp5 = +closure_1_172;
  closure_1_172 = tmp5 + 1;
  closure_1_171[tmp5] = arg1;
  closure_1_173 = closure_1_173 | arg1;
  arg0.lanes = arg0.lanes | arg1;
  const alternate = arg0.alternate;
  if (null < alternate) {
    alternate.lanes = alternate.lanes | arg1;
  }
  if (50 < closure_1_364) {
    closure_1_364 = 0;
    closure_1_365 = null;
    const _Error = Error;
    throw Error("Maximum update depth exceeded. This can happen when a component repeatedly calls setState inside componentWillUpdate or componentDidUpdate. React limits the number of nested updates to prevent infinite loops.");
  } else {
    let _return = tmp.return;
    if (null < _return) {
      do {
        tmp = _return;
        _return = _return.return;
      } while (null < tmp6);
    }
    let stateNode = null;
    if (3 >= tmp.tag) {
      stateNode = tmp.stateNode;
    }
    return stateNode;
  }
}
