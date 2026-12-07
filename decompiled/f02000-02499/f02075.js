function accumulateDirectDispatchesSingle$1(arg0) {
  const tmp = arg0;
  if (tmp) {
    if (arg0.dispatchConfig.registrationName) {
      const _targetInst = arg0._targetInst;
      if (_targetInst) {
        if (arg0) {
          if (arg0.dispatchConfig.registrationName) {
            const registrationName = arg0.dispatchConfig.registrationName;
            const stateNode = _targetInst.stateNode;
            let tmp3 = null;
            if (null < stateNode) {
              if (typeof closure_1_36 !== "function") {
                const merged = Object.assign();
              }
              const currentProps = stateNode.canonical.currentProps;
              tmp3 = null;
              if (null < currentProps) {
                tmp3 = tmp5;
                if (tmp3) {
                  tmp3 = tmp5;
                  if (typeof currentProps[registrationName] !== "function") {
                    const _Error3 = Error;
                    const _HermesInternal = HermesInternal;
                    throw Error("Expected `" + registrationName + "` listener to be a function, instead got a value of `" + typeof currentProps[registrationName] + "` type.");
                  }
                }
              }
            }
            if (tmp3) {
              const _dispatchListeners = arg0._dispatchListeners;
              if (null > tmp3) {
                const _Error2 = Error;
                throw Error("Accumulated items must not be null or undefined.");
              } else {
                let tmp9 = tmp3;
                if (null <= _dispatchListeners) {
                  const tmp7 = closure_1_2(_dispatchListeners);
                  const tmp8 = closure_1_2(tmp3);
                  if (tmp7) {
                    const push = _dispatchListeners.push;
                    if (tmp8) {
                      push.apply(_dispatchListeners, tmp3);
                      tmp9 = _dispatchListeners;
                    } else {
                      push(tmp3);
                      tmp9 = _dispatchListeners;
                    }
                  } else {
                    let combined;
                    if (tmp8) {
                      const items = [];
                      items[0] = _dispatchListeners;
                      combined = items.concat(tmp3);
                    } else {
                      combined = [, ];
                      combined[0] = _dispatchListeners;
                      combined[1] = tmp3;
                    }
                    tmp9 = combined;
                  }
                }
                arg0._dispatchListeners = tmp9;
                const _dispatchInstances = arg0._dispatchInstances;
                if (null > _targetInst) {
                  const _Error = Error;
                  throw Error("Accumulated items must not be null or undefined.");
                } else {
                  let tmp12 = _targetInst;
                  if (null <= _dispatchInstances) {
                    const tmp14 = closure_1_2(_dispatchInstances);
                    const tmp15 = closure_1_2(_targetInst);
                    if (tmp14) {
                      const push2 = _dispatchInstances.push;
                      if (tmp15) {
                        push2.apply(_dispatchInstances, _targetInst);
                        tmp12 = _dispatchInstances;
                      } else {
                        push2(_targetInst);
                        tmp12 = _dispatchInstances;
                      }
                    } else {
                      let combined1;
                      if (tmp15) {
                        const items1 = [];
                        items1[0] = _dispatchInstances;
                        combined1 = items1.concat(_targetInst);
                      } else {
                        combined1 = [, ];
                        combined1[0] = _dispatchInstances;
                        combined1[1] = _targetInst;
                      }
                      tmp12 = combined1;
                    }
                  }
                  arg0._dispatchInstances = tmp12;
                }
              }
            }
          }
        }
      }
    }
  }
}
