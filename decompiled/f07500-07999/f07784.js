function f7784() {
  let _dispatchInstances;
  let _dispatchListeners;
  const obj = { eventName: closure_1_1, nativeEvent: closure_1_2 };
  const obj2 = closure_2_1;
  const RawEventEmitter = closure_2_1.RawEventEmitter;
  RawEventEmitter.emit(closure_1_1, obj);
  const RawEventEmitter2 = closure_2_1.RawEventEmitter;
  RawEventEmitter2.emit("*", obj);
  const tmp2 = closure_1_1;
  const tmp3 = closure_1_2;
  if (null > closure_2_79) {
    let prop = null;
    if (null != obj2.ReactNativeFeatureFlags) {
      prop = obj2.ReactNativeFeatureFlags.enableNativeEventTargetEventDispatching;
    }
    let tmp6Result = typeof prop === "function";
    if (typeof prop === "function") {
      tmp6Result = prop();
    }
    closure_2_79 = tmp6Result;
  }
  const tmp8 = closure_1_3;
  if (closure_2_79) {
    if (null <= tmp8) {
      obj2.dispatchNativeEvent(tmp8, tmp2, tmp3);
    }
  } else {
    const arr = closure_2_66;
    let num3 = 0;
    let tmp9 = null;
    let tmp10 = null;
    if (0 < closure_2_66.length) {
      while (true) {
        let obj3 = arr[num3];
        let tmp11 = num3;
        let tmp12 = tmp9;
        let extractEventsResult = obj3;
        let tmp14 = obj3;
        if (tmp14) {
          let tmp15 = closure_1_1;
          let tmp16 = closure_1_0;
          let tmp17 = closure_1_2;
          let tmp18 = obj3;
          let tmp19 = tmp8;
          extractEventsResult = obj3.extractEvents(closure_1_1, closure_1_0, closure_1_2, tmp8);
          tmp14 = extractEventsResult;
        }
        let tmp20 = tmp9;
        if (extractEventsResult) {
          if (null > tmp14) {
            break;
          } else {
            let tmp24 = tmp14;
            if (null <= tmp9) {
              let tmp21 = closure_2_2;
              let tmp22 = closure_2_2(tmp9);
              let tmp23 = closure_2_2(tmp14);
              if (tmp22) {
                let push = tmp9.push;
                if (tmp23) {
                  let applyResult = push.apply(tmp9, tmp14);
                  tmp24 = tmp9;
                } else {
                  let arr1 = push(tmp14);
                  tmp24 = tmp9;
                }
              } else {
                let combined;
                if (tmp23) {
                  let items = [];
                  items[0] = tmp9;
                  combined = items.concat(tmp14);
                } else {
                  combined = [, ];
                  combined[0] = tmp9;
                  combined[1] = tmp14;
                }
                tmp24 = combined;
              }
            }
            tmp20 = tmp24;
          }
        }
        num3 = num3 + 1;
        tmp9 = tmp20;
        tmp10 = tmp20;
      }
      const _Error3 = Error;
      throw Error("Accumulated items must not be null or undefined.");
    }
    if (null < tmp10) {
      const arr4 = closure_2_77;
      if (null > tmp10) {
        const _Error2 = Error;
        throw Error("Accumulated items must not be null or undefined.");
      } else {
        let tmp30 = tmp10;
        if (null <= arr4) {
          const tmp28 = closure_2_2(arr4);
          const tmp29 = closure_2_2(tmp10);
          if (tmp28) {
            const push2 = arr4.push;
            if (tmp29) {
              push2.apply(arr4, tmp10);
              tmp30 = arr4;
            } else {
              push2(tmp10);
              tmp30 = arr4;
            }
          } else {
            let combined1;
            if (tmp29) {
              const items1 = [];
              items1[0] = arr4;
              combined1 = items1.concat(tmp10);
            } else {
              combined1 = [, ];
              combined1[0] = arr4;
              combined1[1] = tmp10;
            }
            tmp30 = combined1;
          }
        }
        closure_2_77 = tmp30;
      }
    }
    const arr7 = closure_2_77;
    closure_2_77 = null;
    if (closure_2_77) {
      const tmp33 = closure_2_78;
      const _Array = Array;
      if (Array.isArray(arr7)) {
        const item = arr7.forEach(tmp33, undefined);
      } else if (arr7) {
        const call = tmp33.call;
        if (tmp == call) {
          if (arr7) {
            ({ _dispatchListeners, _dispatchInstances } = arr7);
            if (closure_2_2(_dispatchListeners)) {
              if (0 < _dispatchListeners.length) {
                let num4 = 0;
                if (!arr7.isPropagationStopped()) {
                  closure_2_39(arr7, _dispatchListeners[num4], _dispatchInstances[num4]);
                  const sum = num4 + 1;
                  while (sum < _dispatchListeners.length) {
                    num4 = sum;
                    if (arr7.isPropagationStopped()) {
                      break;
                    }
                  }
                }
              }
            } else if (_dispatchListeners) {
              closure_2_39(arr7, _dispatchListeners, _dispatchInstances);
            }
            arr7._dispatchListeners = null;
            arr7._dispatchInstances = null;
            if (!arr7.isPersistent()) {
              const constructor = arr7.constructor;
              constructor.release(arr7);
            }
          }
        } else {
          call(undefined, arr7);
        }
      }
      const tmp44 = closure_2_77;
      if (tmp44) {
        const _Error = Error;
        throw Error("processEventQueue(): Additional events were enqueued while processing an event queue. Support for this has not yet been implemented.");
      } else {
        const tmp45 = closure_2_34;
        if (tmp45) {
          closure_2_34 = false;
          closure_2_35 = null;
          throw closure_2_35;
        }
      }
    }
  }
}
