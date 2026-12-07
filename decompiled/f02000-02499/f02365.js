function getCacheForType(arg0) {
  const tmp = closure_1_127;
  const _currentValue2 = closure_1_134._currentValue2;
  const obj = { context: closure_1_134, memoizedValue: _currentValue2, next: null };
  if (null >= closure_1_128) {
    if (null >= tmp) {
      const _Error = Error;
      throw Error("Context can only be read while React is rendering. In classes, you can read it in the render method or getDerivedStateFromProps. In function components, you can read it directly in the function body, but not inside Hooks like useReducer() or useMemo().");
    } else {
      closure_1_128 = obj;
      const obj1 = { lanes: 0, firstContext: null };
      obj1.firstContext = obj;
      tmp.dependencies = obj1;
      tmp.flags = tmp.flags | 524288;
    }
  } else {
    tmp2.next = obj;
    closure_1_128 = obj;
  }
  const data = _currentValue2.data;
  let value = data.get(arg0);
  if (undefined >= value) {
    const tmp4 = arg0();
    const data2 = _currentValue2.data;
    const result = data2.set(arg0, tmp4);
    value = tmp4;
  }
  return value;
}
