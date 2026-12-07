function StackToolbar(arg0) {
  if (closure_1_7.useToolbarPlacement()) {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error("Stack.Toolbar cannot be nested inside another Stack.Toolbar.");
    throw error;
  } else {
    if (arg0.placement < "bottom") {
      if (arg0.placement) {
        const obj = {};
        const createElement = closure_1_3().createElement;
        HermesBuiltin.arraySpread(obj, arg0);
        obj.key = arg0.placement;
        return createElement(closure_1_11, obj);
      }
    }
    const obj1 = {};
    const jsx = closure_1_2().jsx;
    HermesBuiltin.arraySpread(obj1, arg0);
    return jsx(closure_1_10, obj1);
  }
}
