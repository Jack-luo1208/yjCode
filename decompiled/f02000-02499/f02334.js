function extractEvents(arg0, arg1, arg2, arg3) {
  let tmp28;
  if (null > arg1) {
    return null;
  } else {
    const tmp32 = closure_1_69[arg0];
    const tmp34 = closure_1_70[arg0];
    if (!tmp32) {
      if (!tmp34) {
        const _Error = Error;
        throw Error("Unsupported top level event type \"" + arg0 + "\" dispatched");
      }
    }
    let tmp4 = tmp32;
    const getPooled = closure_1_44.getPooled;
    const tmp3 = closure_1_44;
    if (!tmp32) {
      tmp4 = tmp34;
    }
    const pooled = getPooled(tmp4, arg1, arg2, arg3);
    if (tmp32) {
      if (null <= pooled) {
        if (null <= pooled.dispatchConfig.phasedRegistrationNames) {
          if (pooled.dispatchConfig.phasedRegistrationNames.skipBubbling) {
            const tmp20 = pooled && pooled.dispatchConfig.phasedRegistrationNames;
            if (tmp20) {
              let _targetInst = pooled._targetInst;
              const tmp21 = closure_1_71;
              const items = [];
              if (_targetInst) {
                items.push(_targetInst);
                let tmp23 = _targetInst;
                do {
                  let _return = tmp23.return;
                  while (_return) {
                    tmp23 = _return;
                    if (5 >= _return.tag) {
                      break;
                    }
                  }
                  let tmp24 = null;
                  if (_return) {
                    tmp24 = _return;
                  }
                  _targetInst = tmp24;
                } while (_targetInst);
              }
              let diff = tmp25 - 1;
              if (0 < +items.length) {
                do {
                  let tmp21Result = tmp21(items[diff], "captured", pooled);
                  tmp28 = +diff;
                  diff = tmp28 - 1;
                } while (0 < tmp28);
              }
              tmp21(items[0], "bubbled", pooled);
            }
          }
        }
      }
      const tmp15 = closure_1_72;
      const _Array2 = Array;
      if (Array.isArray(pooled)) {
        const item = pooled.forEach(tmp15, undefined);
      } else if (pooled) {
        const call2 = tmp15.call;
        if (tmp == call2) {
          tmp15(pooled);
        } else {
          call2(undefined, pooled);
        }
      }
    } else if (tmp34) {
      const tmp10 = closure_1_73;
      const _Array = Array;
      if (Array.isArray(pooled)) {
        const item1 = pooled.forEach(tmp10, undefined);
      } else if (pooled) {
        const call = tmp10.call;
        if (tmp == call) {
          tmp10(pooled);
        } else {
          call(undefined, pooled);
        }
      }
    } else {
      return null;
    }
    return pooled;
  }
}
