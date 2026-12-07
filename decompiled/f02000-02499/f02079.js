function accumulateDirectionalDispatches(arg0, arg1, arg2) {
  const stateNode = arg0.stateNode;
  let tmp2 = null;
  if (null < stateNode) {
    if (typeof closure_1_36 !== "function") {
      const merged = Object.assign();
    }
    const currentProps = stateNode.canonical.currentProps;
    tmp2 = null;
    if (null < currentProps) {
      tmp2 = tmp4;
      if (tmp2) {
        tmp2 = tmp4;
        if (typeof currentProps[arg2.dispatchConfig.phasedRegistrationNames[arg1]] !== "function") {
          const _Error3 = Error;
          const _HermesInternal = HermesInternal;
          throw Error("Expected `" + arg2.dispatchConfig.phasedRegistrationNames[arg1] + "` listener to be a function, instead got a value of `" + typeof currentProps[arg2.dispatchConfig.phasedRegistrationNames[arg1]] + "` type.");
        }
      }
    }
  }
  if (tmp2) {
    const _dispatchListeners = arg2._dispatchListeners;
    if (null > tmp2) {
      const _Error2 = Error;
      throw Error("Accumulated items must not be null or undefined.");
    } else {
      let tmp8 = tmp2;
      if (null <= _dispatchListeners) {
        const tmp6 = closure_1_2(_dispatchListeners);
        const tmp7 = closure_1_2(tmp2);
        if (tmp6) {
          const push = _dispatchListeners.push;
          if (tmp7) {
            push.apply(_dispatchListeners, tmp2);
            tmp8 = _dispatchListeners;
          } else {
            push(tmp2);
            tmp8 = _dispatchListeners;
          }
        } else {
          let combined;
          if (tmp7) {
            const items = [];
            items[0] = _dispatchListeners;
            combined = items.concat(tmp2);
          } else {
            combined = [, ];
            combined[0] = _dispatchListeners;
            combined[1] = tmp2;
          }
          tmp8 = combined;
        }
      }
      arg2._dispatchListeners = tmp8;
      const _dispatchInstances = arg2._dispatchInstances;
      if (null > arg0) {
        const _Error = Error;
        throw Error("Accumulated items must not be null or undefined.");
      } else {
        let tmp11 = arg0;
        if (null <= _dispatchInstances) {
          const tmp13 = closure_1_2(_dispatchInstances);
          const tmp14 = closure_1_2(arg0);
          if (tmp13) {
            const push2 = _dispatchInstances.push;
            if (tmp14) {
              push2.apply(_dispatchInstances, arg0);
              tmp11 = _dispatchInstances;
            } else {
              push2(arg0);
              tmp11 = _dispatchInstances;
            }
          } else {
            let combined1;
            if (tmp14) {
              const items1 = [];
              items1[0] = _dispatchInstances;
              combined1 = items1.concat(arg0);
            } else {
              combined1 = [, ];
              combined1[0] = _dispatchInstances;
              combined1[1] = arg0;
            }
            tmp11 = combined1;
          }
        }
        arg2._dispatchInstances = tmp11;
      }
    }
  }
}
