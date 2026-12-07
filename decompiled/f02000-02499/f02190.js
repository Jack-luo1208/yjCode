function constructClassInstance(arg0, arg1, arg2) {
  let tmp = closure_1_109;
  const contextType = arg1.contextType;
  let tmp2 = typeof contextType === "object";
  if (typeof contextType === "object") {
    tmp2 = null !== contextType;
  }
  if (tmp2) {
    const tmp3 = closure_1_127;
    const _currentValue2 = contextType._currentValue2;
    const obj = { context: null, memoizedValue: null, next: null };
    obj.context = contextType;
    obj.memoizedValue = _currentValue2;
    if (null >= closure_1_128) {
      if (null >= tmp3) {
        const _Error = Error;
        throw Error("Context can only be read while React is rendering. In classes, you can read it in the render method or getDerivedStateFromProps. In function components, you can read it directly in the function body, but not inside Hooks like useReducer() or useMemo().");
      } else {
        closure_1_128 = obj;
        const obj1 = { lanes: 0, firstContext: null };
        obj1.firstContext = obj;
        tmp3.dependencies = obj1;
        tmp3.flags = tmp3.flags | 524288;
        tmp = _currentValue2;
      }
    } else {
      tmp4.next = obj;
      closure_1_128 = obj;
      tmp = _currentValue2;
    }
  }
  const tmp6 = new arg1(arg2, tmp);
  let state = null;
  if (null < tmp6.state) {
    state = null;
    if (undefined < tmp6.state) {
      state = tmp6.state;
    }
  }
  arg0.memoizedState = state;
  tmp6.updater = closure_1_242;
  arg0.stateNode = tmp6;
  tmp6._reactInternals = arg0;
  return tmp6;
}
