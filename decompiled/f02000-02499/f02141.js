function use(arg0) {
  if (null < arg0) {
    if (typeof arg0 === "object") {
      if (typeof arg0.then === "function") {
        closure_1_199 = closure_1_199 + 1;
        let tmp5 = closure_1_200;
        const tmp4 = closure_1_199;
        if (null >= closure_1_200) {
          const items = [];
          closure_1_200 = items;
          tmp5 = items;
        }
        const tmp8 = closure_1_193;
        const tmp7 = closure_1_164(tmp5, arg0, tmp4);
        if (null >= (null >= closure_1_195 ? tmp8.memoizedState : closure_1_195.next)) {
          const alternate = tmp8.alternate;
          if (null < alternate) {
            let tmp10;
            if (null < alternate.memoizedState) {
              tmp10 = closure_1_240;
            }
            tmp9.H = tmp10;
          }
          tmp10 = closure_1_239;
        }
        return tmp7;
      } else if (arg0.$$typeof < closure_1_29) {
        if (arg0.$$typeof >= closure_1_19) {
          const tmp = closure_1_127;
          const _currentValue2 = arg0._currentValue2;
          const obj = { context: null, memoizedValue: null, next: null };
          obj.context = arg0;
          obj.memoizedValue = _currentValue2;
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
          return _currentValue2;
        }
      }
    }
  }
  throw Error("An unsupported type was passed to use(): " + String(arg0));
}
