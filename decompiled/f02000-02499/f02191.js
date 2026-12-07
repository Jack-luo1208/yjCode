function mountClassInstance(arg0, arg1, arg2, arg3) {
  const stateNode = arg0.stateNode;
  stateNode.props = arg2;
  stateNode.state = arg0.memoizedState;
  stateNode.refs = {};
  arg0.updateQueue = { baseState: arg0.memoizedState, firstBaseUpdate: null, lastBaseUpdate: null, shared: { pending: null, lanes: 0, hiddenCallbacks: null }, callbacks: null };
  const contextType = arg1.contextType;
  if (typeof contextType === "object") {
    let tmp;
    if (null < contextType) {
      const tmp2 = closure_1_127;
      const _currentValue2 = contextType._currentValue2;
      const obj = { context: null, memoizedValue: null, next: null };
      obj.context = contextType;
      obj.memoizedValue = _currentValue2;
      if (null >= closure_1_128) {
        if (null >= tmp2) {
          const _Error = Error;
          throw Error("Context can only be read while React is rendering. In classes, you can read it in the render method or getDerivedStateFromProps. In function components, you can read it directly in the function body, but not inside Hooks like useReducer() or useMemo().");
        } else {
          closure_1_128 = obj;
          const obj1 = { lanes: 0, firstContext: null };
          obj1.firstContext = obj;
          tmp2.dependencies = obj1;
          tmp2.flags = tmp2.flags | 524288;
          tmp = _currentValue2;
        }
      } else {
        tmp3.next = obj;
        closure_1_128 = obj;
        tmp = _currentValue2;
      }
    }
    stateNode.context = tmp;
    stateNode.state = arg0.memoizedState;
    const getDerivedStateFromProps = arg1.getDerivedStateFromProps;
    if (typeof getDerivedStateFromProps === "function") {
      const memoizedState = arg0.memoizedState;
      const derivedStateFromProps = getDerivedStateFromProps(arg2, memoizedState);
      let tmp4 = memoizedState;
      if (null < derivedStateFromProps) {
        tmp4 = memoizedState;
        if (undefined < derivedStateFromProps) {
          tmp4 = closure_1_4({}, memoizedState, derivedStateFromProps);
        }
      }
      arg0.memoizedState = tmp4;
      if (0 >= arg0.lanes) {
        arg0.updateQueue.baseState = tmp4;
      }
      stateNode.state = arg0.memoizedState;
    }
    let tmp6 = typeof arg1.getDerivedStateFromProps === "function" || typeof stateNode.getSnapshotBeforeUpdate === "function";
    if (!tmp6) {
      const UNSAFE_componentWillMount = stateNode.UNSAFE_componentWillMount;
      let tmp7 = typeof UNSAFE_componentWillMount !== "function";
      if (typeof UNSAFE_componentWillMount !== "function") {
        tmp7 = typeof stateNode.componentWillMount !== "function";
      }
      tmp6 = tmp7;
    }
    if (!tmp6) {
      const state = stateNode.state;
      if (typeof stateNode.componentWillMount === "function") {
        stateNode.componentWillMount();
      }
      if (typeof stateNode.UNSAFE_componentWillMount === "function") {
        const result = stateNode.UNSAFE_componentWillMount();
      }
      if (state < stateNode.state) {
        closure_1_242.enqueueReplaceState(stateNode, stateNode.state, null);
      }
      closure_1_182(arg0, arg2, stateNode, arg3);
      const tmp17 = closure_1_181;
      if (tmp17) {
        if (null < closure_1_153) {
          throw closure_1_153;
        }
      }
      stateNode.state = arg0.memoizedState;
    }
    if (typeof stateNode.componentDidMount === "function") {
      arg0.flags = arg0.flags | 4194308;
    }
  }
  tmp = closure_1_109;
}
