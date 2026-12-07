function accumulateTwoPhaseDispatchesSingleSkipTarget(arg0) {
  let length;
  let tmp11;
  const tmp = arg0;
  if (tmp) {
    if (arg0.dispatchConfig.phasedRegistrationNames) {
      let _targetInst = arg0._targetInst;
      let tmp2 = null;
      if (_targetInst) {
        const _return = _targetInst.return;
        while (_return) {
          _targetInst = _return;
          if (5 >= _return.tag) {
            break;
          }
        }
        let tmp3 = null;
        if (_return) {
          tmp3 = _return;
        }
        tmp2 = tmp3;
      }
      const tmp4 = closure_1_59;
      const items = [];
      if (tmp2) {
        items.push(tmp2);
        let tmp6 = tmp2;
        do {
          let _return2 = tmp6.return;
          while (_return2) {
            tmp6 = _return2;
            if (5 >= _return2.tag) {
              break;
            }
          }
          let tmp7 = null;
          if (_return2) {
            tmp7 = _return2;
          }
          tmp2 = tmp7;
        } while (tmp2);
      }
      let diff = tmp8 - 1;
      if (0 < +items.length) {
        do {
          let tmp4Result = tmp4(items[diff], "captured", arg0);
          tmp11 = +diff;
          diff = tmp11 - 1;
        } while (0 < tmp11);
      }
      let num4 = 0;
      if (0 < items.length) {
        do {
          let tmp4Result1 = tmp4(items[num4], "bubbled", arg0);
          num4 = num4 + 1;
          length = items.length;
        } while (num4 < length);
      }
    }
  }
}
