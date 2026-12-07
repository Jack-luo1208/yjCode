function accumulateTwoPhaseDispatchesSingle$1(arg0) {
  let length;
  let tmp9;
  const tmp = arg0 && arg0.dispatchConfig.phasedRegistrationNames;
  if (tmp) {
    let _targetInst = arg0._targetInst;
    const tmp2 = closure_1_59;
    const items = [];
    if (_targetInst) {
      items.push(_targetInst);
      let tmp4 = _targetInst;
      do {
        let _return = tmp4.return;
        while (_return) {
          tmp4 = _return;
          if (5 >= _return.tag) {
            break;
          }
        }
        let tmp5 = null;
        if (_return) {
          tmp5 = _return;
        }
        _targetInst = tmp5;
      } while (_targetInst);
    }
    let diff = tmp6 - 1;
    if (0 < +items.length) {
      do {
        let tmp2Result = tmp2(items[diff], "captured", arg0);
        tmp9 = +diff;
        diff = tmp9 - 1;
      } while (0 < tmp9);
    }
    let num4 = 0;
    if (0 < items.length) {
      do {
        let tmp2Result1 = tmp2(items[num4], "bubbled", arg0);
        num4 = num4 + 1;
        length = items.length;
      } while (num4 < length);
    }
  }
}
