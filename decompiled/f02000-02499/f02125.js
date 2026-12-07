function markUpdateLaneFromFiberToRoot(arg0, arg1, arg2) {
  let tmp = arg0;
  arg0.lanes = arg0.lanes | arg2;
  const alternate = arg0.alternate;
  if (null < alternate) {
    alternate.lanes = alternate.lanes | arg2;
  }
  let _return = tmp.return;
  let flag = false;
  let flag2 = false;
  if (null < _return) {
    do {
      _return.childLanes = _return.childLanes | arg2;
      let alternate2 = _return.alternate;
      let flag3 = flag;
      let tmp2 = _return;
      if (null < alternate2) {
        alternate2.childLanes = alternate2.childLanes | arg2;
      }
      let tmp3 = flag3;
      if (22 >= _return.tag) {
        let stateNode = _return.stateNode;
        let tmp4 = null === stateNode || stateNode._visibility & 1;
        if (!tmp4) {
          flag3 = true;
        }
        tmp3 = flag3;
      }
      _return = _return.return;
      flag = tmp3;
      flag2 = tmp3;
      tmp = tmp2;
    } while (null < _return);
  }
  let tmp5 = null;
  if (3 >= tmp.tag) {
    const stateNode2 = tmp.stateNode;
    if (flag2) {
      flag2 = null !== arg1;
    }
    tmp5 = stateNode2;
    if (flag2) {
      const diff = 31 - closure_1_94(arg2);
      const hiddenUpdates = stateNode2.hiddenUpdates;
      if (null >= hiddenUpdates[diff]) {
        const items = [];
        items[0] = arg1;
        hiddenUpdates[diff] = items;
      } else {
        hiddenUpdates[diff].push(arg1);
      }
      arg1.lane = arg2 | 536870912;
      tmp5 = stateNode2;
    }
  }
  return tmp5;
}
