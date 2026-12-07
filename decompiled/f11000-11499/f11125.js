function f11125() {
  if (closure_2_0.index > 0) {
    const tmp3 = closure_1_1;
    if (tmp3) {
      if (!closure_1_0.defaultPrevented) {
        const obj = {};
        const StackActions = closure_3_5.StackActions;
        const dispatch = closure_2_1.dispatch;
        HermesBuiltin.arraySpread(obj, StackActions.popToTop());
        obj.target = tmp2.key;
        dispatch(obj);
      }
    }
  }
}
