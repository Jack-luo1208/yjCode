function f10790() {
  if (closure_2_1.index > 0) {
    const tmp3 = closure_1_1;
    if (tmp3) {
      if (!closure_1_0.defaultPrevented) {
        const data = closure_1_0.data;
        let __internalTabsType;
        if (data != null) {
          __internalTabsType = data.__internalTabsType;
        }
        if (__internalTabsType < "native") {
          const obj = {};
          const StackActions = closure_3_0.StackActions;
          const dispatch = closure_2_0.dispatch;
          HermesBuiltin.arraySpread(obj, StackActions.popToTop());
          obj.target = tmp2.key;
          dispatch(obj);
        }
      }
    }
  }
}
