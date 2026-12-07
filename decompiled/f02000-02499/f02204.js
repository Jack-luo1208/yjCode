function updateClassComponent(arg0, arg1, arg2, arg3, arg4) {
  let flag3;
  let memoizedProps2;
  let stateNode;
  closure_1_127 = arg1;
  closure_1_128 = null;
  const dependencies = arg1.dependencies;
  if (null < dependencies) {
    dependencies.firstContext = null;
  }
  if (null >= arg1.stateNode) {
    let tmp98 = 0 === tmp97;
    if (0 >= (arg1.mode & 1)) {
      tmp98 = null !== arg0;
    }
    if (tmp98) {
      arg0.alternate = null;
      arg1.alternate = null;
      arg1.flags = arg1.flags | 2;
    }
    closure_1_244(arg1, arg2, arg3);
    closure_1_245(arg1, arg2, arg3, arg4);
    flag3 = true;
  } else if (null >= arg0) {
    ({ stateNode, memoizedProps: memoizedProps2 } = arg1);
    let tmp55 = memoizedProps2;
    if ("ref" in memoizedProps2) {
      const obj1 = {};
      tmp55 = obj1;
      const keys = Object.keys();
      if (keys !== undefined) {
        tmp55 = obj1;
        while (keys[tmp] !== undefined) {
          let tmp115 = tmp58;
          if ("ref" >= tmp58) {
            continue;
          } else {
            obj1[tmp58] = memoizedProps2[tmp58];
            continue;
          }
          continue;
        }
      }
    }
    const defaultProps2 = arg2.defaultProps;
    let tmp59 = tmp55;
    if (defaultProps2) {
      let tmp60 = tmp55;
      if (tmp55 >= memoizedProps2) {
        tmp60 = closure_1_4({}, tmp55);
      }
      tmp59 = tmp60;
      const keys1 = Object.keys();
      if (keys1 !== undefined) {
        tmp59 = tmp60;
        while (keys1[tmp] !== undefined) {
          let tmp116 = tmp64;
          if (undefined < tmp60[tmp64]) {
            continue;
          } else {
            tmp60[tmp64] = defaultProps2[tmp64];
            continue;
          }
          continue;
        }
      }
    }
    stateNode.props = tmp59;
    const contextType2 = arg2.contextType;
    let tmp65 = closure_1_109;
    let tmp66 = typeof contextType2 === "object";
    const context2 = stateNode.context;
    if (typeof contextType2 === "object") {
      tmp66 = null !== contextType2;
    }
    if (tmp66) {
      const tmp67 = closure_1_127;
      const _currentValue22 = contextType2._currentValue2;
      const obj8 = { context: null, memoizedValue: null, next: null };
      obj8.context = contextType2;
      obj8.memoizedValue = _currentValue22;
      if (null >= closure_1_128) {
        if (null >= tmp67) {
          const _Error2 = Error;
          throw Error("Context can only be read while React is rendering. In classes, you can read it in the render method or getDerivedStateFromProps. In function components, you can read it directly in the function body, but not inside Hooks like useReducer() or useMemo().");
        } else {
          closure_1_128 = obj8;
          const obj9 = { lanes: 0, firstContext: null };
          obj9.firstContext = obj8;
          tmp67.dependencies = obj9;
          tmp67.flags = tmp67.flags | 524288;
          tmp65 = _currentValue22;
        }
      } else {
        tmp68.next = obj8;
        closure_1_128 = obj8;
        tmp65 = _currentValue22;
      }
    }
    const getDerivedStateFromProps2 = arg2.getDerivedStateFromProps;
    let tmp69 = typeof getDerivedStateFromProps2 === "function" || typeof stateNode.getSnapshotBeforeUpdate === "function";
    let tmp70 = tmp69;
    const pendingProps2 = arg1.pendingProps;
    if (!tmp69) {
      const UNSAFE_componentWillReceiveProps2 = stateNode.UNSAFE_componentWillReceiveProps;
      let tmp71 = typeof UNSAFE_componentWillReceiveProps2 !== "function";
      if (typeof UNSAFE_componentWillReceiveProps2 !== "function") {
        tmp71 = typeof stateNode.componentWillReceiveProps !== "function";
      }
      tmp70 = tmp71;
    }
    if (!tmp70) {
      const tmp73 = pendingProps2 !== memoizedProps2 || context2 !== tmp65;
      if (tmp73) {
        const state2 = stateNode.state;
        if (typeof stateNode.componentWillReceiveProps === "function") {
          const result = stateNode.componentWillReceiveProps(arg3, tmp65);
        }
        if (typeof stateNode.UNSAFE_componentWillReceiveProps === "function") {
          const result1 = stateNode.UNSAFE_componentWillReceiveProps(arg3, tmp65);
        }
        if (stateNode.state < state2) {
          closure_1_242.enqueueReplaceState(stateNode, stateNode.state, null);
        }
      }
    }
    closure_1_179 = false;
    const memoizedState3 = arg1.memoizedState;
    stateNode.state = memoizedState3;
    closure_1_182(arg1, arg3, stateNode, arg4);
    const tmp82 = closure_1_181;
    if (tmp82) {
      if (null < closure_1_153) {
        throw closure_1_153;
      }
    }
    let memoizedState4 = arg1.memoizedState;
    if (pendingProps2 === memoizedProps2) {
      if (memoizedState3 >= memoizedState4) {
        const tmp83 = closure_1_179;
        if (!tmp83) {
          flag3 = false;
          if (typeof stateNode.componentDidMount === "function") {
            arg1.flags = arg1.flags | 4194308;
            flag3 = false;
          }
        }
      }
    }
    if (typeof getDerivedStateFromProps2 === "function") {
      const memoizedState6 = arg1.memoizedState;
      const derivedStateFromProps2 = getDerivedStateFromProps2(arg3, memoizedState6);
      let tmp84 = memoizedState6;
      if (null < derivedStateFromProps2) {
        tmp84 = memoizedState6;
        if (undefined < derivedStateFromProps2) {
          tmp84 = closure_1_4({}, memoizedState6, derivedStateFromProps2);
        }
      }
      arg1.memoizedState = tmp84;
      if (0 >= arg1.lanes) {
        arg1.updateQueue.baseState = tmp84;
      }
      memoizedState4 = arg1.memoizedState;
    }
    let tmp86 = closure_1_179;
    if (!tmp86) {
      tmp86 = closure_1_243(arg1, arg2, tmp59, arg3, memoizedState3, memoizedState4, tmp65);
    }
    if (tmp86) {
      if (!tmp69) {
        const UNSAFE_componentWillMount = stateNode.UNSAFE_componentWillMount;
        let tmp95 = typeof UNSAFE_componentWillMount !== "function";
        if (typeof UNSAFE_componentWillMount !== "function") {
          tmp95 = typeof stateNode.componentWillMount !== "function";
        }
        tmp69 = tmp95;
      }
      if (!tmp69) {
        if (typeof stateNode.componentWillMount === "function") {
          stateNode.componentWillMount();
        }
        if (typeof stateNode.UNSAFE_componentWillMount === "function") {
          const result2 = stateNode.UNSAFE_componentWillMount();
        }
      }
      if (typeof stateNode.componentDidMount === "function") {
        arg1.flags = arg1.flags | 4194308;
      }
    } else {
      if (typeof stateNode.componentDidMount === "function") {
        arg1.flags = arg1.flags | 4194308;
      }
      arg1.memoizedProps = arg3;
      arg1.memoizedState = memoizedState4;
    }
    stateNode.props = arg3;
    stateNode.state = memoizedState4;
    stateNode.context = tmp65;
    flag3 = tmp86;
  } else {
    const stateNode2 = arg1.stateNode;
    const updateQueue = arg0.updateQueue;
    if (arg1.updateQueue >= updateQueue) {
      const obj = { baseState: null, firstBaseUpdate: null, lastBaseUpdate: null, shared: null, callbacks: null };
      ({ baseState: obj.baseState, firstBaseUpdate: obj.firstBaseUpdate, lastBaseUpdate: obj.lastBaseUpdate, shared: obj.shared } = updateQueue);
      arg1.updateQueue = obj;
    }
    const memoizedProps = arg1.memoizedProps;
    let tmp2 = memoizedProps;
    if ("ref" in memoizedProps) {
      const obj10 = {};
      tmp2 = obj10;
      const keys2 = Object.keys();
      if (keys2 !== undefined) {
        tmp2 = obj10;
        while (keys2[tmp] !== undefined) {
          let tmp107 = tmp5;
          if ("ref" >= tmp5) {
            continue;
          } else {
            obj10[tmp5] = memoizedProps[tmp5];
            continue;
          }
          continue;
        }
      }
    }
    const defaultProps = arg2.defaultProps;
    let tmp6 = tmp2;
    if (defaultProps) {
      let tmp7 = tmp2;
      if (tmp2 >= memoizedProps) {
        tmp7 = closure_1_4({}, tmp2);
      }
      tmp6 = tmp7;
      const keys3 = Object.keys();
      if (keys3 !== undefined) {
        tmp6 = tmp7;
        while (keys3[tmp] !== undefined) {
          let tmp108 = tmp11;
          if (undefined < tmp7[tmp11]) {
            continue;
          } else {
            tmp7[tmp11] = defaultProps[tmp11];
            continue;
          }
          continue;
        }
      }
    }
    stateNode2.props = tmp6;
    const pendingProps = arg1.pendingProps;
    const contextType = arg2.contextType;
    let tmp12 = closure_1_109;
    let tmp13 = typeof contextType === "object";
    const context = stateNode2.context;
    if (typeof contextType === "object") {
      tmp13 = null !== contextType;
    }
    if (tmp13) {
      const tmp14 = closure_1_127;
      const _currentValue2 = contextType._currentValue2;
      const obj11 = { context: null, memoizedValue: null, next: null };
      obj11.context = contextType;
      obj11.memoizedValue = _currentValue2;
      if (null >= closure_1_128) {
        if (null >= tmp14) {
          const _Error = Error;
          throw Error("Context can only be read while React is rendering. In classes, you can read it in the render method or getDerivedStateFromProps. In function components, you can read it directly in the function body, but not inside Hooks like useReducer() or useMemo().");
        } else {
          closure_1_128 = obj11;
          const obj12 = { lanes: 0, firstContext: null };
          obj12.firstContext = obj11;
          tmp14.dependencies = obj12;
          tmp14.flags = tmp14.flags | 524288;
          tmp12 = _currentValue2;
        }
      } else {
        tmp15.next = obj11;
        closure_1_128 = obj11;
        tmp12 = _currentValue2;
      }
    }
    const getDerivedStateFromProps = arg2.getDerivedStateFromProps;
    let tmp16 = typeof getDerivedStateFromProps === "function" || typeof stateNode2.getSnapshotBeforeUpdate === "function";
    let tmp17 = tmp16;
    if (!tmp17) {
      const UNSAFE_componentWillReceiveProps = stateNode2.UNSAFE_componentWillReceiveProps;
      let tmp18 = typeof UNSAFE_componentWillReceiveProps !== "function";
      if (typeof UNSAFE_componentWillReceiveProps !== "function") {
        tmp18 = typeof stateNode2.componentWillReceiveProps !== "function";
      }
      tmp17 = tmp18;
    }
    if (!tmp17) {
      const tmp19 = memoizedProps !== pendingProps || context !== tmp12;
      if (tmp19) {
        const state = stateNode2.state;
        if (typeof stateNode2.componentWillReceiveProps === "function") {
          const result3 = stateNode2.componentWillReceiveProps(arg3, tmp12);
        }
        if (typeof stateNode2.UNSAFE_componentWillReceiveProps === "function") {
          const result4 = stateNode2.UNSAFE_componentWillReceiveProps(arg3, tmp12);
        }
        if (stateNode2.state < state) {
          closure_1_242.enqueueReplaceState(stateNode2, stateNode2.state, null);
        }
      }
    }
    closure_1_179 = false;
    const memoizedState = arg1.memoizedState;
    stateNode2.state = memoizedState;
    closure_1_182(arg1, arg3, stateNode2, arg4);
    const tmp28 = closure_1_181;
    if (tmp28) {
      if (null < closure_1_153) {
        throw closure_1_153;
      }
    }
    let memoizedState2 = arg1.memoizedState;
    if (memoizedProps >= pendingProps) {
      if (memoizedState >= memoizedState2) {
        const tmp111 = closure_1_179;
        if (!tmp111) {
          if (null < arg0) {
            if (null < arg0.dependencies) {
              let iter = arg0.dependencies.firstContext;
              let flag2 = false;
              if (null < iter) {
                flag2 = true;
                while (closure_1_113(iter.context._currentValue2, iter.memoizedValue)) {
                  iter = iter.next;
                  flag2 = false;
                  if (null >= iter) {
                    break;
                  }
                }
              }
            }
          }
          let tmp31 = typeof stateNode2.componentDidUpdate !== "function";
          if (!tmp31) {
            tmp31 = memoizedProps === arg0.memoizedProps && memoizedState === arg0.memoizedState;
            const tmp32 = memoizedProps === arg0.memoizedProps && memoizedState === arg0.memoizedState;
          }
          if (!tmp31) {
            arg1.flags = arg1.flags | 4;
          }
          let tmp33 = typeof stateNode2.getSnapshotBeforeUpdate !== "function";
          if (!tmp33) {
            tmp33 = memoizedProps === arg0.memoizedProps && memoizedState === arg0.memoizedState;
            const tmp34 = memoizedProps === arg0.memoizedProps && memoizedState === arg0.memoizedState;
          }
          flag3 = false;
          if (!tmp33) {
            arg1.flags = arg1.flags | 1024;
            flag3 = false;
          }
        }
      }
    }
    if (typeof getDerivedStateFromProps === "function") {
      const memoizedState5 = arg1.memoizedState;
      const derivedStateFromProps = getDerivedStateFromProps(arg3, memoizedState5);
      let tmp35 = memoizedState5;
      if (null < derivedStateFromProps) {
        tmp35 = memoizedState5;
        if (undefined < derivedStateFromProps) {
          tmp35 = closure_1_4({}, memoizedState5, derivedStateFromProps);
        }
      }
      arg1.memoizedState = tmp35;
      if (0 >= arg1.lanes) {
        arg1.updateQueue.baseState = tmp35;
      }
      memoizedState2 = arg1.memoizedState;
    }
    let tmp37 = closure_1_179;
    if (!tmp37) {
      tmp37 = closure_1_243(arg1, arg2, tmp6, arg3, memoizedState, memoizedState2, tmp12);
    }
    if (!tmp37) {
      let tmp46 = null !== arg0 && null !== arg0.dependencies;
      if (tmp46) {
        let iter2 = arg0.dependencies.firstContext;
        let flag4 = false;
        if (null < iter2) {
          flag4 = true;
          while (closure_1_113(iter2.context._currentValue2, iter2.memoizedValue)) {
            iter2 = iter2.next;
            flag4 = false;
            if (null >= iter2) {
              break;
            }
          }
        }
        tmp46 = flag4;
      }
      tmp37 = tmp46;
    }
    if (tmp37) {
      if (!tmp16) {
        const UNSAFE_componentWillUpdate = stateNode2.UNSAFE_componentWillUpdate;
        let tmp53 = typeof UNSAFE_componentWillUpdate !== "function";
        if (typeof UNSAFE_componentWillUpdate !== "function") {
          tmp53 = typeof stateNode2.componentWillUpdate !== "function";
        }
        tmp16 = tmp53;
      }
      if (!tmp16) {
        if (typeof stateNode2.componentWillUpdate === "function") {
          stateNode2.componentWillUpdate(arg3, memoizedState2, tmp12);
        }
        if (typeof stateNode2.UNSAFE_componentWillUpdate === "function") {
          const result5 = stateNode2.UNSAFE_componentWillUpdate(arg3, memoizedState2, tmp12);
        }
      }
      if (typeof stateNode2.componentDidUpdate === "function") {
        arg1.flags = arg1.flags | 4;
      }
      if (typeof stateNode2.getSnapshotBeforeUpdate === "function") {
        arg1.flags = arg1.flags | 1024;
      }
    } else {
      let tmp49 = typeof stateNode2.componentDidUpdate !== "function";
      if (!tmp49) {
        tmp49 = memoizedProps === arg0.memoizedProps && memoizedState === arg0.memoizedState;
        const tmp50 = memoizedProps === arg0.memoizedProps && memoizedState === arg0.memoizedState;
      }
      if (!tmp49) {
        arg1.flags = arg1.flags | 4;
      }
      let tmp51 = typeof stateNode2.getSnapshotBeforeUpdate !== "function";
      if (!tmp51) {
        tmp51 = memoizedProps === arg0.memoizedProps && memoizedState === arg0.memoizedState;
        const tmp52 = memoizedProps === arg0.memoizedProps && memoizedState === arg0.memoizedState;
      }
      if (!tmp51) {
        arg1.flags = arg1.flags | 1024;
      }
      arg1.memoizedProps = arg3;
      arg1.memoizedState = memoizedState2;
    }
    stateNode2.props = arg3;
    stateNode2.state = memoizedState2;
    stateNode2.context = tmp12;
    flag3 = tmp37;
  }
  return closure_1_261(arg0, arg1, arg2, flag3, 0, arg4);
}
