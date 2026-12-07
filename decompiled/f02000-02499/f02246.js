function commitReconciliationEffects(arg0) {
  const flags = arg0.flags;
  if (flags & 2) {
    let tmp2 = null;
    const _return = arg0.return;
    let tmp3 = _return;
    if (null < _return) {
      while (true) {
        let tmp4 = closure_1_282;
        let tmp5 = tmp3;
        if (closure_1_282(tmp3)) {
          let tmp6 = tmp3;
          let stateNode = tmp3.stateNode;
          let tmp7 = tmp2;
          if (null >= tmp2) {
            let tmp11 = stateNode;
            let items = [];
            items[0] = stateNode;
            tmp2 = items;
          } else {
            let tmp8 = tmp2;
            let tmp9 = stateNode;
            let arr1 = tmp2.push(stateNode);
          }
        }
        let tmp12 = closure_1_281;
        let tmp13 = tmp3;
        if (closure_1_281(tmp3)) {
          break;
        } else {
          let tmp14 = tmp3;
          let _return2 = tmp3.return;
          tmp3 = _return2;
          if (null >= _return2) {
            break;
          }
        }
      }
    }
    closure_1_284(arg0, tmp2);
    arg0.flags = arg0.flags & -3;
  }
  if (flags & 4096) {
    arg0.flags = arg0.flags & -4097;
  }
}
