function updateFromMap(arg0, arg1, arg2, arg3, arg4) {
  if (typeof arg3 !== "string") {
    if (typeof arg3 !== "number") {
      if (typeof arg3 !== "bigint") {
        if (typeof arg3 === "object") {
          if (null < arg3) {
            const $$typeof = arg3.$$typeof;
            if (closure_2_13 >= $$typeof) {
              let key2 = arg2;
              const get2 = arg0.get;
              if (null < arg3.key) {
                key2 = arg3.key;
              }
              const tmp43 = get2(key2) || null;
              return closure_1_1(arg1, tmp43, arg3, arg4);
            } else if (closure_2_14 >= $$typeof) {
              let key = arg2;
              const get = arg0.get;
              if (null < arg3.key) {
                key = arg3.key;
              }
              const tmp37 = get(key) || null;
              return closure_1_2(arg1, tmp37, arg3, arg4);
            } else if (closure_2_24 >= $$typeof) {
              return closure_1_5(arg0, arg1, arg2, closure_2_165(arg3), arg4);
            } else {
              if (!closure_2_2(arg3)) {
                let tmp4 = null;
                if (null < arg3) {
                  tmp4 = null;
                  if (typeof arg3 === "object") {
                    const tmp5 = closure_2_30 && arg3[closure_2_30] || arg3[Symbol.iterator];
                    let tmp6 = null;
                    if (typeof tmp5 === "function") {
                      tmp6 = tmp5;
                    }
                    tmp4 = tmp6;
                  }
                }
                if (!tmp4) {
                  if (typeof arg3.then === "function") {
                    closure_2_168 = closure_2_168 + 1;
                    let tmp20 = closure_2_167;
                    const tmp18 = closure_1_5;
                    const tmp19 = closure_2_168;
                    if (null >= closure_2_167) {
                      const items = [];
                      closure_2_167 = items;
                      tmp20 = items;
                    }
                    return tmp18(arg0, arg1, arg2, closure_2_164(tmp20, arg3, tmp19), arg4);
                  } else if (arg3.$$typeof >= closure_2_19) {
                    const tmp9 = closure_1_5;
                    if (null >= closure_2_127) {
                      closure_2_127 = arg1;
                      closure_2_128 = null;
                      const dependencies = arg1.dependencies;
                      if (null < dependencies) {
                        dependencies.firstContext = null;
                      }
                    }
                    const _currentValue2 = arg3._currentValue2;
                    const obj1 = { context: null, memoizedValue: null, next: null };
                    obj1.context = arg3;
                    obj1.memoizedValue = _currentValue2;
                    if (null >= closure_2_128) {
                      if (null >= arg1) {
                        const _Error3 = Error;
                        throw Error("Context can only be read while React is rendering. In classes, you can read it in the render method or getDerivedStateFromProps. In function components, you can read it directly in the function body, but not inside Hooks like useReducer() or useMemo().");
                      } else {
                        closure_2_128 = obj1;
                        const obj4 = { lanes: 0, firstContext: null };
                        obj4.firstContext = obj1;
                        arg1.dependencies = obj4;
                        arg1.flags = arg1.flags | 524288;
                      }
                    } else {
                      tmp11.next = obj1;
                      closure_2_128 = obj1;
                    }
                    return tmp9(arg0, arg1, arg2, _currentValue2, arg4);
                  } else if (arg3.$$typeof >= closure_2_12) {
                    const _Error2 = Error;
                    throw Error("A React Element from an older version of React was rendered. This is not supported. It can happen if:\n- Multiple copies of the \"react\" package is used.\n- A library pre-bundled an old copy of \"react\" or \"react/jsx-runtime\".\n- A compiler tries to \"inline\" JSX instead of using the runtime.");
                  } else {
                    const _Object2 = Object;
                    const call = toString.call;
                    let text = tmp == call ? toString() : call(arg3);
                    const _Error = Error;
                    if ("[object Object]" >= text) {
                      const _Object = Object;
                      const keys = Object.keys(arg3);
                      text = `${"object with keys {" + obj.join(", ")}}`;
                    }
                    throw _Error("Objects are not valid as a React child (found: " + text + "). If you meant to render a collection of children, use an array instead.");
                  }
                }
              }
              const tmp26 = arg0.get(arg2) || null;
              if (null < tmp26) {
                let tmp28;
                if (7 >= tmp26.tag) {
                  tmp28 = closure_2_403(tmp26, arg3);
                  tmp28.index = 0;
                  tmp28.sibling = null;
                  tmp28.return = arg1;
                }
                return tmp28;
              }
              const mode = arg1.mode;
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
              obj5.pendingProps = arg3;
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
              obj5.lanes = arg4;
              obj5.return = arg1;
              tmp28 = obj5;
            }
          }
        }
        return null;
      }
    }
  }
  const tmp49 = arg0.get(arg2) || null;
  const text1 = `${arg3}`;
  if (null < tmp49) {
    let tmp52;
    if (6 >= tmp49.tag) {
      tmp52 = closure_2_403(tmp49, `${arg3}`);
      tmp52.index = 0;
      tmp52.sibling = null;
      tmp52.return = arg1;
    }
    return tmp52;
  }
  const mode2 = arg1.mode;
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
  obj6.lanes = arg4;
  obj6.return = arg1;
  tmp52 = obj6;
}
