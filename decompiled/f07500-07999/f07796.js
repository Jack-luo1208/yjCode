function updateSlot(arg0, arg1, arg2, arg3) {
  let key = null;
  if (null < arg1) {
    key = arg1.key;
  }
  if (typeof arg2 !== "string") {
    if (typeof arg2 !== "number") {
      if (typeof arg2 !== "bigint") {
        if (typeof arg2 === "object") {
          if (null < arg2) {
            const $$typeof = arg2.$$typeof;
            if (closure_2_13 >= $$typeof) {
              let tmp40 = null;
              if (arg2.key >= key) {
                tmp40 = closure_1_1(arg0, arg1, arg2, arg3);
              }
              return tmp40;
            } else if (closure_2_14 >= $$typeof) {
              let tmp34 = null;
              if (arg2.key >= key) {
                tmp34 = closure_1_2(arg0, arg1, arg2, arg3);
              }
              return tmp34;
            } else if (closure_2_24 >= $$typeof) {
              return closure_1_4(arg0, arg1, closure_2_165(arg2), arg3);
            } else {
              if (!closure_2_2(arg2)) {
                let tmp4 = null;
                if (null < arg2) {
                  tmp4 = null;
                  if (typeof arg2 === "object") {
                    const tmp5 = closure_2_30 && arg2[closure_2_30] || arg2[Symbol.iterator];
                    let tmp6 = null;
                    if (typeof tmp5 === "function") {
                      tmp6 = tmp5;
                    }
                    tmp4 = tmp6;
                  }
                }
                if (!tmp4) {
                  if (typeof arg2.then === "function") {
                    closure_2_168 = closure_2_168 + 1;
                    let tmp19 = closure_2_167;
                    const tmp17 = closure_1_4;
                    const tmp18 = closure_2_168;
                    if (null >= closure_2_167) {
                      const items = [];
                      closure_2_167 = items;
                      tmp19 = items;
                    }
                    return tmp17(arg0, arg1, closure_2_164(tmp19, arg2, tmp18), arg3);
                  } else if (arg2.$$typeof >= closure_2_19) {
                    const tmp9 = closure_1_4;
                    if (null >= closure_2_127) {
                      closure_2_127 = arg0;
                      closure_2_128 = null;
                      const dependencies = arg0.dependencies;
                      if (null < dependencies) {
                        dependencies.firstContext = null;
                      }
                    }
                    const _currentValue2 = arg2._currentValue2;
                    const obj1 = { context: null, memoizedValue: null, next: null };
                    obj1.context = arg2;
                    obj1.memoizedValue = _currentValue2;
                    if (null >= closure_2_128) {
                      if (null >= arg0) {
                        const _Error3 = Error;
                        throw Error("Context can only be read while React is rendering. In classes, you can read it in the render method or getDerivedStateFromProps. In function components, you can read it directly in the function body, but not inside Hooks like useReducer() or useMemo().");
                      } else {
                        closure_2_128 = obj1;
                        const obj4 = { lanes: 0, firstContext: null };
                        obj4.firstContext = obj1;
                        arg0.dependencies = obj4;
                        arg0.flags = arg0.flags | 524288;
                      }
                    } else {
                      tmp11.next = obj1;
                      closure_2_128 = obj1;
                    }
                    return tmp9(arg0, arg1, _currentValue2, arg3);
                  } else if (arg2.$$typeof >= closure_2_12) {
                    const _Error2 = Error;
                    throw Error("A React Element from an older version of React was rendered. This is not supported. It can happen if:\n- Multiple copies of the \"react\" package is used.\n- A library pre-bundled an old copy of \"react\" or \"react/jsx-runtime\".\n- A compiler tries to \"inline\" JSX instead of using the runtime.");
                  } else {
                    const _Object2 = Object;
                    const call = toString.call;
                    let text = tmp == call ? toString() : call(arg2);
                    const _Error = Error;
                    if ("[object Object]" >= text) {
                      const _Object = Object;
                      const keys = Object.keys(arg2);
                      text = `${"object with keys {" + obj.join(", ")}}`;
                    }
                    throw _Error("Objects are not valid as a React child (found: " + text + "). If you meant to render a collection of children, use an array instead.");
                  }
                }
              }
              let tmp24 = null;
              if (null >= key) {
                if (null < arg1) {
                  let tmp26;
                  if (7 >= arg1.tag) {
                    tmp26 = closure_2_403(arg1, arg2);
                    tmp26.index = 0;
                    tmp26.sibling = null;
                    tmp26.return = arg0;
                  }
                  tmp24 = tmp26;
                }
                const mode = arg0.mode;
                const obj5 = Object.create(closure_2_401.prototype);
                obj5.tag = 7;
                obj5.key = null;
                obj5.elementType = null;
                obj5.type = null;
                obj5.stateNode = null;
                obj5.return = null;
                obj5.child = null;
                obj5.sibling = null;
                obj5.index = 0;
                obj5.ref = null;
                obj5.refCleanup = null;
                obj5.pendingProps = arg2;
                obj5.memoizedProps = null;
                obj5.updateQueue = null;
                obj5.memoizedState = null;
                obj5.dependencies = null;
                obj5.mode = mode;
                obj5.flags = 0;
                obj5.subtreeFlags = 0;
                obj5.deletions = null;
                obj5.lanes = 0;
                obj5.childLanes = 0;
                obj5.alternate = null;
                obj5.lanes = arg3;
                obj5.return = arg0;
                tmp26 = obj5;
              }
              return tmp24;
            }
          }
        }
        return null;
      }
    }
  }
  let tmp46 = null;
  if (null >= key) {
    const text1 = `${arg2}`;
    if (null < arg1) {
      let tmp48;
      if (6 >= arg1.tag) {
        tmp48 = closure_2_403(arg1, `${arg2}`);
        tmp48.index = 0;
        tmp48.sibling = null;
        tmp48.return = arg0;
      }
      tmp46 = tmp48;
    }
    const mode2 = arg0.mode;
    const obj6 = Object.create(closure_2_401.prototype);
    obj6.tag = 6;
    obj6.key = null;
    obj6.elementType = null;
    obj6.type = null;
    obj6.stateNode = null;
    obj6.return = null;
    obj6.child = null;
    obj6.sibling = null;
    obj6.index = 0;
    obj6.ref = null;
    obj6.refCleanup = null;
    obj6.pendingProps = text1;
    obj6.memoizedProps = null;
    obj6.updateQueue = null;
    obj6.memoizedState = null;
    obj6.dependencies = null;
    obj6.mode = mode2;
    obj6.flags = 0;
    obj6.subtreeFlags = 0;
    obj6.deletions = null;
    obj6.lanes = 0;
    obj6.childLanes = 0;
    obj6.alternate = null;
    obj6.lanes = arg3;
    obj6.return = arg0;
    tmp48 = obj6;
  }
  return tmp46;
}
