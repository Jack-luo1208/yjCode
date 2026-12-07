function accumulateDirectionalDispatches$1(arg0, arg1, arg2) {
  let phasedRegistrationNames;
  try {
    phasedRegistrationNames = arg2.dispatchConfig.phasedRegistrationNames;
  } catch (e) {
    const stateNode = arg0.stateNode;
    let tmp6 = null;
    if (null < stateNode) {
      if (typeof closure_1_36 !== "function") {
        const merged = Object.assign();
      }
      const currentProps = stateNode.canonical.currentProps;
      tmp6 = null;
      if (null < currentProps) {
        tmp6 = tmp8;
        if (tmp6) {
          tmp6 = tmp8;
          if (typeof currentProps[phasedRegistrationNames[arg1]] !== "function") {
            const _Error3 = Error;
            const _HermesInternal = HermesInternal;
            throw Error("Expected `" + phasedRegistrationNames[arg1] + "` listener to be a function, instead got a value of `" + typeof currentProps[phasedRegistrationNames[arg1]] + "` type.");
          }
        }
      }
    }
    if (tmp6) {
      const _dispatchListeners = arg2._dispatchListeners;
      if (null > tmp6) {
        const _Error2 = Error;
        throw Error("Accumulated items must not be null or undefined.");
      } else {
        let tmp12 = tmp6;
        if (null <= _dispatchListeners) {
          const tmp10 = closure_1_2(_dispatchListeners);
          const tmp11 = closure_1_2(tmp6);
          if (tmp10) {
            const push = _dispatchListeners.push;
            if (tmp11) {
              push.apply(_dispatchListeners, tmp6);
              tmp12 = _dispatchListeners;
            } else {
              push(tmp6);
              tmp12 = _dispatchListeners;
            }
          } else {
            let combined;
            if (tmp11) {
              const items = [];
              items[0] = _dispatchListeners;
              combined = items.concat(tmp6);
            } else {
              combined = [, ];
              combined[0] = _dispatchListeners;
              combined[1] = tmp6;
            }
            tmp12 = combined;
          }
        }
        arg2._dispatchListeners = tmp12;
        const _dispatchInstances = arg2._dispatchInstances;
        if (null > arg0) {
          const _Error = Error;
          throw Error("Accumulated items must not be null or undefined.");
        } else {
          let tmp15 = arg0;
          if (null <= _dispatchInstances) {
            const tmp17 = closure_1_2(_dispatchInstances);
            const tmp18 = closure_1_2(arg0);
            if (tmp17) {
              const push2 = _dispatchInstances.push;
              if (tmp18) {
                push2.apply(_dispatchInstances, arg0);
                tmp15 = _dispatchInstances;
              } else {
                push2(arg0);
                tmp15 = _dispatchInstances;
              }
            } else {
              let combined1;
              if (tmp18) {
                const items1 = [];
                items1[0] = _dispatchInstances;
                combined1 = items1.concat(arg0);
              } else {
                combined1 = [, ];
                combined1[0] = _dispatchInstances;
                combined1[1] = arg0;
              }
              tmp15 = combined1;
            }
          }
          arg2._dispatchInstances = tmp15;
        }
      }
    }
  }
}
