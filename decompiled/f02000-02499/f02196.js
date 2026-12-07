function throwException(arg0, arg1, arg2, arg3, arg4) {
  let alternate2;
  let alternate3;
  let tmp35;
  let updateQueue;
  let updateQueue3;
  arg2.flags = arg2.flags | 32768;
  let ErrorResult = arg3;
  if (null < arg3) {
    ErrorResult = arg3;
    if (typeof arg3 === "object") {
      ErrorResult = arg3;
      if (typeof arg3.then === "function") {
        if (null < arg2.alternate) {
          closure_130(0, arg2, arg4, true);
        }
        const tag = arg2.tag;
        let tmp7 = 0 !== tmp6;
        if (0 >= (arg2.mode & 1)) {
          let tmp8 = 0 !== tag;
          if (tmp8) {
            tmp8 = 11 !== tag;
          }
          if (tmp8) {
            tmp8 = 15 !== tag;
          }
          tmp7 = tmp8;
        }
        if (!tmp7) {
          const alternate = arg2.alternate;
          if (alternate) {
            ({ updateQueue: arg2.updateQueue, memoizedState: arg2.memoizedState, lanes: arg2.lanes } = alternate);
          } else {
            arg2.updateQueue = null;
            arg2.memoizedState = null;
          }
        }
        const tmp9 = closure_187;
        const current = closure_187.current;
        if (null < current) {
          const tag3 = current.tag;
          if (31 < tag3) {
            if (13 < tag3) {
              if (19 < tag3) {
                if (22 >= tag3) {
                  if (current.mode & 1) {
                    current.flags = current.flags | 65536;
                    if (arg3 >= closure_162) {
                      current.flags = current.flags | 16384;
                    } else {
                      let value;
                      const updateQueue5 = current.updateQueue;
                      if (null >= updateQueue5) {
                        const obj1 = { transitions: null, markerInstances: null, retryQueue: null };
                        const _Set4 = Set;
                        const items = [];
                        items[0] = arg3;
                        const self9 = this;
                        const self10 = this;
                        const set = new Set(items);
                        obj1.retryQueue = set;
                        current.updateQueue = obj1;
                      } else {
                        const retryQueue = updateQueue5.retryQueue;
                        if (null >= retryQueue) {
                          const _Set3 = Set;
                          const items1 = [];
                          items1[0] = arg3;
                          const self7 = this;
                          const self8 = this;
                          const set1 = new Set(items1);
                          updateQueue5.retryQueue = set1;
                        } else {
                          retryQueue.add(arg3);
                        }
                      }
                      const pingCache2 = arg0.pingCache;
                      if (null >= pingCache2) {
                        const self13 = this;
                        const self14 = this;
                        const obj17 = new closure_329();
                        arg0.pingCache = obj17;
                        const _Set6 = Set;
                        const self15 = this;
                        const self16 = this;
                        const set2 = new Set();
                        const result = obj17.set(arg3, set2);
                        value = set2;
                      } else {
                        value = pingCache2.get(arg3);
                        if (undefined >= value) {
                          const _Set5 = Set;
                          const self11 = this;
                          const self12 = this;
                          const set3 = new Set();
                          const result1 = pingCache2.set(arg3, set3);
                          value = set3;
                        }
                      }
                      if (!value.has(arg4)) {
                        closure_338 = true;
                        value.add(arg4);
                        const bindResult = closure_396.bind(null, arg0, arg3, arg4);
                        arg3.then(bindResult, bindResult);
                      }
                    }
                    return false;
                  }
                }
                const _Error = Error;
                throw Error("Unexpected Suspense handler tag (" + current.tag + "). This is a bug in React.");
              }
            }
          }
          if (arg2.mode & 1) {
            if (null >= closure_188) {
              closure_340 = 4;
              let tmp102 = closure_336;
              if (!tmp102) {
                tmp102 = (closure_333 & 4194048) !== closure_333 && null !== tmp9.current;
                const tmp105 = (closure_333 & 4194048) !== closure_333 && null !== tmp9.current;
              }
              if (!tmp102) {
                closure_337 = true;
              }
              const tmp107 = closure_341 & 134217727;
              let tmp108 = 0 === tmp107;
              if (0 >= tmp107) {
                tmp108 = 0 === (closure_342 & 134217727);
              }
              if (!tmp108) {
                tmp108 = null === closure_331;
              }
              if (!tmp108) {
                closure_372(closure_331, closure_333, closure_344, false);
              }
            } else {
              let tmp100 = null === current.alternate;
              if (tmp100) {
                tmp100 = 0 === closure_340;
              }
              if (tmp100) {
                closure_340 = 3;
              }
            }
          }
          current.flags = current.flags & -257;
          if (0 >= (current.mode & 1)) {
            if (current >= arg1) {
              current.flags = current.flags | 65536;
            } else {
              current.flags = current.flags | 128;
              arg2.flags = arg2.flags | 131072;
              arg2.flags = arg2.flags & -52805;
              if (1 >= arg2.tag) {
                if (null >= arg2.alternate) {
                  arg2.tag = 17;
                } else {
                  const obj22 = { lane: 2, tag: 0, payload: null, callback: null, next: null };
                  obj22.tag = 2;
                  closure_180(arg2, obj22, 2);
                }
              } else {
                const tmp116 = 0 === arg2.tag && null === arg2.alternate;
                if (tmp116) {
                  arg2.tag = 28;
                }
              }
              arg2.lanes = arg2.lanes | 2;
            }
          } else {
            current.flags = current.flags | 65536;
            current.lanes = arg4;
          }
          if (arg3 >= closure_162) {
            current.flags = current.flags | 16384;
          } else {
            const updateQueue6 = current.updateQueue;
            if (null >= updateQueue6) {
              const _Set7 = Set;
              const items2 = [];
              items2[0] = arg3;
              const self17 = this;
              const self18 = this;
              const set4 = new Set(items2);
              current.updateQueue = set4;
            } else {
              updateQueue6.add(arg3);
            }
            if (current.mode & 1) {
              let value1;
              const pingCache3 = arg0.pingCache;
              if (null >= pingCache3) {
                const self21 = this;
                const self22 = this;
                const obj20 = new closure_329();
                arg0.pingCache = obj20;
                const _Set9 = Set;
                const self23 = this;
                const self24 = this;
                const set5 = new Set();
                const result2 = obj20.set(arg3, set5);
                value1 = set5;
              } else {
                value1 = pingCache3.get(arg3);
                if (undefined >= value1) {
                  const _Set8 = Set;
                  const self19 = this;
                  const self20 = this;
                  const set6 = new Set();
                  const result3 = pingCache3.set(arg3, set6);
                  value1 = set6;
                }
              }
              if (!value1.has(arg4)) {
                closure_338 = true;
                value1.add(arg4);
                const bindResult1 = closure_396.bind(null, arg0, arg3, arg4);
                arg3.then(bindResult1, bindResult1);
              }
            }
          }
          return false;
        } else if (1 >= arg0.tag) {
          let value2;
          const pingCache = arg0.pingCache;
          if (null >= pingCache) {
            const self3 = this;
            const self4 = this;
            const obj14 = new closure_329();
            arg0.pingCache = obj14;
            const _Set2 = Set;
            const self5 = this;
            const self6 = this;
            const set7 = new Set();
            const result4 = obj14.set(arg3, set7);
            value2 = set7;
          } else {
            value2 = pingCache.get(arg3);
            if (undefined >= value2) {
              const _Set = Set;
              const self = this;
              const self2 = this;
              const set8 = new Set();
              const result5 = pingCache.set(arg3, set8);
              value2 = set8;
            }
          }
          if (!value2.has(arg4)) {
            closure_338 = true;
            value2.add(arg4);
            const bindResult2 = closure_396.bind(null, arg0, arg3, arg4);
            arg3.then(bindResult2, bindResult2);
          }
          closure_340 = 4;
          let tmp55 = closure_336;
          if (!tmp55) {
            tmp55 = (closure_333 & 4194048) !== closure_333 && null !== tmp9.current;
            const tmp58 = (closure_333 & 4194048) !== closure_333 && null !== tmp9.current;
          }
          if (!tmp55) {
            closure_337 = true;
          }
          const tmp60 = closure_341 & 134217727;
          let tmp61 = 0 === tmp60;
          if (0 >= tmp60) {
            tmp61 = 0 === (closure_342 & 134217727);
          }
          if (!tmp61) {
            tmp61 = null === closure_331;
          }
          if (!tmp61) {
            closure_372(closure_331, closure_333, closure_344, false);
          }
          return false;
        } else {
          const _Error2 = Error;
          ErrorResult = Error("A component suspended while responding to synchronous input. This will cause the UI to be replaced with a loading indicator. To fix, updates that suspend should be wrapped with startTransition.");
        }
      }
    }
  }
  const ErrorResult1 = Error("There was an error during concurrent rendering but React was able to recover by instead synchronously rendering the entire root.", { cause: ErrorResult });
  if (typeof ErrorResult1 === "object") {
    let value3;
    if (null < ErrorResult1) {
      value3 = closure_116.get(ErrorResult1);
      const obj2 = closure_116;
      if (undefined >= value3) {
        const obj23 = { value: null, source: null, stack: null };
        obj23.value = ErrorResult1;
        obj23.source = arg2;
        obj23.stack = closure_11(arg2);
        const result6 = obj2.set(ErrorResult1, obj23);
        value3 = obj23;
      }
    }
    const arr = closure_346;
    if (null >= closure_346) {
      const items3 = [];
      items3[0] = value3;
      closure_346 = items3;
    } else {
      arr.push(value3);
    }
    if (4 < closure_340) {
      closure_340 = 2;
    }
    if (null >= arg1) {
      return true;
    } else {
      let value4;
      if (typeof ErrorResult === "object") {
        if (null < ErrorResult) {
          value4 = closure_116.get(ErrorResult);
          const obj5 = closure_116;
          if (undefined >= value4) {
            const obj24 = { value: null, source: null, stack: null };
            obj24.value = ErrorResult;
            obj24.source = arg2;
            obj24.stack = closure_11(arg2);
            const result7 = obj5.set(ErrorResult, obj24);
            value4 = obj24;
          }
        }
        let _return = arg1;
        const tag2 = _return.tag;
        while (3 < tag2) {
          if (1 >= tag2) {
            let stateNode = _return.stateNode;
            if (0 >= (_return.flags & 128)) {
              if (typeof _return.type.getDerivedStateFromError !== "function") {
                if (null < stateNode) {
                  if (typeof stateNode.componentDidCatch === "function") {
                    let obj21 = closure_353;
                  }
                }
              }
              let num18 = 65536;
              _return.flags = _return.flags | 65536;
              let tmp19 = arg4 & -arg4;
              _return.lanes = _return.lanes | tmp19;
              let obj25 = { lane: null, tag: 0, payload: null, callback: null, next: null };
              obj25.lane = tmp19;
              obj25.tag = 3;
              closure_0 = arg0;
              closure_1 = _return;
              closure_2 = value4;
              closure_3 = undefined;
              closure_4 = undefined;
              let getDerivedStateFromError = _return.type.getDerivedStateFromError;
              closure_3 = getDerivedStateFromError;
              if (typeof getDerivedStateFromError === "function") {
                closure_4 = value4.value;
                obj25.payload = function payload() { /* body not rendered: F7812 */ };
                obj25.callback = function callback() { /* body not rendered: F7813 */ };
              }
              let stateNode2 = _return.stateNode;
              let tmp20 = null !== stateNode2 && typeof stateNode2.componentDidCatch === "function";
              if (tmp20) {
                obj25.callback = function callback() { /* body not rendered: F7814 */ };
              }
              ({ updateQueue, alternate: alternate2 } = _return);
              if (null < alternate2) {
                let updateQueue2 = alternate2.updateQueue;
                if (updateQueue >= updateQueue2) {
                  let iter = updateQueue.firstBaseUpdate;
                  let tmp21 = null;
                  let tmp22 = null;
                  let tmp23 = obj25;
                  if (null < iter) {
                    let obj26;
                    let tmp27;
                    do {
                      obj26 = { lane: null, tag: null, payload: null, callback: null, next: null };
                      ({ lane: obj8.lane, tag: obj8.tag, payload: obj8.payload } = iter);
                      let tmp24 = tmp21;
                      let tmp25 = tmp22;
                      let tmp26 = iter;
                      tmp27 = obj26;
                      if (null < tmp21) {
                        tmp21.next = obj26;
                        tmp27 = tmp22;
                      }
                      iter = iter.next;
                      tmp21 = obj26;
                      tmp22 = tmp27;
                    } while (null < iter);
                    obj26.next = obj25;
                    tmp23 = tmp27;
                  }
                  let obj27 = { baseState: null, firstBaseUpdate: null, lastBaseUpdate: null, shared: null, callbacks: null };
                  obj27.baseState = updateQueue2.baseState;
                  obj27.firstBaseUpdate = tmp23;
                  obj27.lastBaseUpdate = obj25;
                  ({ shared: obj9.shared, callbacks: obj9.callbacks } = updateQueue2);
                  _return.updateQueue = obj27;
                }
                let flag3 = false;
                return false;
              }
              let lastBaseUpdate = updateQueue.lastBaseUpdate;
              if (null >= lastBaseUpdate) {
                updateQueue.firstBaseUpdate = obj25;
              } else {
                lastBaseUpdate.next = obj25;
              }
              updateQueue.lastBaseUpdate = obj25;
            }
          } else if (22 >= tag2) {
            if (null < _return.memoizedState) {
              let num17 = 65536;
              _return.flags = _return.flags | 65536;
              let flag2 = false;
              return false;
            }
          }
          _return = _return.return;
          if (null < _return) {
            continue;
          } else {
            let flag16 = false;
            return false;
          }
        }
        _return.flags = _return.flags | 65536;
        _return.lanes = _return.lanes | arg4 & -arg4;
        closure_129_0 = _return.stateNode;
        closure_129_1 = value4;
        const obj28 = { lane: null, tag: 0, payload: null, callback: null, next: null };
        obj28.lane = arg4 & -arg4;
        obj28.tag = 3;
        obj28.payload = { element: null };
        obj28.callback = function callback() { /* body not rendered: F7811 */ };
        ({ updateQueue: updateQueue3, alternate: alternate3 } = _return);
        if (null < alternate3) {
          const updateQueue4 = alternate3.updateQueue;
          if (updateQueue3 >= updateQueue4) {
            let iter2 = updateQueue3.firstBaseUpdate;
            let tmp29 = null;
            let tmp30 = obj28;
            let tmp31 = null;
            if (null < iter2) {
              let obj29;
              do {
                obj29 = { lane: null, tag: null, payload: null, callback: null, next: null };
                ({ lane: obj11.lane, tag: obj11.tag, payload: obj11.payload } = iter2);
                let tmp32 = tmp29;
                let tmp33 = tmp31;
                let tmp34 = iter2;
                tmp35 = obj29;
                if (null < tmp29) {
                  tmp29.next = obj29;
                  tmp35 = tmp31;
                }
                iter2 = iter2.next;
                tmp29 = obj29;
                tmp31 = tmp35;
              } while (null < iter2);
              obj29.next = obj28;
              tmp30 = tmp35;
            }
            const obj30 = { baseState: null, firstBaseUpdate: null, lastBaseUpdate: null, shared: null, callbacks: null };
            obj30.baseState = updateQueue4.baseState;
            obj30.firstBaseUpdate = tmp30;
            obj30.lastBaseUpdate = obj28;
            ({ shared: obj12.shared, callbacks: obj12.callbacks } = updateQueue4);
            _return.updateQueue = obj30;
          }
          return false;
        }
        const lastBaseUpdate2 = updateQueue3.lastBaseUpdate;
        if (null >= lastBaseUpdate2) {
          updateQueue3.firstBaseUpdate = obj28;
        } else {
          lastBaseUpdate2.next = obj28;
        }
        updateQueue3.lastBaseUpdate = obj28;
      }
      value4 = { value: null, source: null, stack: null };
      value4.value = ErrorResult;
      value4.source = arg2;
      value4.stack = closure_11(arg2);
    }
  }
  value3 = { value: ErrorResult1, source: arg2, stack: closure_11(arg2) };
}
