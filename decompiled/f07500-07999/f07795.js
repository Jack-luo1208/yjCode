function createChild(arg0, arg1, arg2) {
  if (typeof arg1 !== "string") {
    if (typeof arg1 !== "number") {
      if (typeof arg1 !== "bigint") {
        if (typeof arg1 === "object") {
          if (null < arg1) {
            const $$typeof = arg1.$$typeof;
            if (closure_2_13 >= $$typeof) {
              const tmp26 = closure_2_404(arg1.type, arg1.key, arg1.props, 0, arg0.mode, arg2);
              let tmp27 = null;
              if (undefined < arg1.props.ref) {
                tmp27 = ref;
              }
              tmp26.ref = tmp27;
              tmp26.return = arg0;
              return tmp26;
            } else if (closure_2_14 >= $$typeof) {
              const mode2 = arg0.mode;
              const key = arg1.key;
              const tmp21 = null < arg1.children ? arg1.children : [];
              const obj1 = Object.create(closure_2_401.prototype);
              obj1.tag = 4;
              obj1.key = key;
              obj1.elementType = null;
              obj1.type = null;
              obj1.stateNode = null;
              obj1.return = null;
              obj1.child = null;
              obj1.sibling = null;
              obj1.index = 0;
              obj1.ref = null;
              obj1.refCleanup = null;
              obj1.pendingProps = tmp21;
              obj1.memoizedProps = null;
              obj1.updateQueue = null;
              obj1.memoizedState = null;
              obj1.dependencies = null;
              obj1.mode = mode2;
              obj1.flags = 0;
              obj1.subtreeFlags = 0;
              obj1.deletions = null;
              obj1.lanes = 0;
              obj1.childLanes = 0;
              obj1.alternate = null;
              obj1.lanes = arg2;
              const obj5 = { containerInfo: null, pendingChildren: null, implementation: null };
              ({ containerInfo: obj4.containerInfo, implementation: obj4.implementation } = arg1);
              obj1.stateNode = obj5;
              obj1.return = arg0;
              return obj1;
            } else if (closure_2_24 >= $$typeof) {
              return closure_1_3(arg0, closure_2_165(arg1), arg2);
            } else {
              if (!closure_2_2(arg1)) {
                let tmp4 = null;
                if (null < arg1) {
                  tmp4 = null;
                  if (typeof arg1 === "object") {
                    const tmp5 = closure_2_30 && arg1[closure_2_30] || arg1[Symbol.iterator];
                    let tmp6 = null;
                    if (typeof tmp5 === "function") {
                      tmp6 = tmp5;
                    }
                    tmp4 = tmp6;
                  }
                }
                if (!tmp4) {
                  if (typeof arg1.then === "function") {
                    closure_2_168 = closure_2_168 + 1;
                    let tmp15 = closure_2_167;
                    const tmp13 = closure_1_3;
                    const tmp14 = closure_2_168;
                    if (null >= closure_2_167) {
                      const items = [];
                      closure_2_167 = items;
                      tmp15 = items;
                    }
                    return tmp13(arg0, closure_2_164(tmp15, arg1, tmp14), arg2);
                  } else if (arg1.$$typeof >= closure_2_19) {
                    const tmp9 = closure_1_3;
                    if (null >= closure_2_127) {
                      closure_2_127 = arg0;
                      closure_2_128 = null;
                      const dependencies = arg0.dependencies;
                      if (null < dependencies) {
                        dependencies.firstContext = null;
                      }
                    }
                    const _currentValue2 = arg1._currentValue2;
                    const obj6 = { context: null, memoizedValue: null, next: null };
                    obj6.context = arg1;
                    obj6.memoizedValue = _currentValue2;
                    if (null >= closure_2_128) {
                      if (null >= arg0) {
                        const _Error3 = Error;
                        throw Error("Context can only be read while React is rendering. In classes, you can read it in the render method or getDerivedStateFromProps. In function components, you can read it directly in the function body, but not inside Hooks like useReducer() or useMemo().");
                      } else {
                        closure_2_128 = obj6;
                        const obj7 = { lanes: 0, firstContext: null };
                        obj7.firstContext = obj6;
                        arg0.dependencies = obj7;
                        arg0.flags = arg0.flags | 524288;
                      }
                    } else {
                      tmp11.next = obj6;
                      closure_2_128 = obj6;
                    }
                    return tmp9(arg0, _currentValue2, arg2);
                  } else if (arg1.$$typeof >= closure_2_12) {
                    const _Error2 = Error;
                    throw Error("A React Element from an older version of React was rendered. This is not supported. It can happen if:\n- Multiple copies of the \"react\" package is used.\n- A library pre-bundled an old copy of \"react\" or \"react/jsx-runtime\".\n- A compiler tries to \"inline\" JSX instead of using the runtime.");
                  } else {
                    const _Object2 = Object;
                    const call = toString.call;
                    let text = tmp == call ? toString() : call(arg1);
                    const _Error = Error;
                    if ("[object Object]" >= text) {
                      const _Object = Object;
                      const keys = Object.keys(arg1);
                      text = `${"object with keys {" + obj.join(", ")}}`;
                    }
                    throw _Error("Objects are not valid as a React child (found: " + text + "). If you meant to render a collection of children, use an array instead.");
                  }
                }
              }
              const mode = arg0.mode;
              const obj8 = Object.create(closure_2_401.prototype);
              obj8.tag = 7;
              obj8.key = null;
              obj8.elementType = null;
              obj8.type = null;
              obj8.stateNode = null;
              obj8.return = null;
              obj8.child = null;
              obj8.sibling = null;
              obj8.index = 0;
              obj8.ref = null;
              obj8.refCleanup = null;
              obj8.pendingProps = arg1;
              obj8.memoizedProps = null;
              obj8.updateQueue = null;
              obj8.memoizedState = null;
              obj8.dependencies = null;
              obj8.mode = mode;
              obj8.flags = 0;
              obj8.subtreeFlags = 0;
              obj8.deletions = null;
              obj8.lanes = 0;
              obj8.childLanes = 0;
              obj8.alternate = null;
              obj8.lanes = arg2;
              obj8.return = arg0;
              return obj8;
            }
          }
        }
        return null;
      }
    }
  }
  const text1 = `${arg1}`;
  const mode3 = arg0.mode;
  const obj9 = Object.create(closure_2_401.prototype);
  obj9.tag = 6;
  obj9.key = null;
  obj9.elementType = null;
  obj9.type = null;
  obj9.stateNode = null;
  obj9.return = null;
  obj9.child = null;
  obj9.sibling = null;
  obj9.index = 0;
  obj9.ref = null;
  obj9.refCleanup = null;
  obj9.pendingProps = text1;
  obj9.memoizedProps = null;
  obj9.updateQueue = null;
  obj9.memoizedState = null;
  obj9.dependencies = null;
  obj9.mode = mode3;
  obj9.flags = 0;
  obj9.subtreeFlags = 0;
  obj9.deletions = null;
  obj9.lanes = 0;
  obj9.childLanes = 0;
  obj9.alternate = null;
  obj9.lanes = arg2;
  obj9.return = arg0;
  return obj9;
}
