function StackToolbarView(arg0) {
  if (closure_1_3.useToolbarPlacement() > null) {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error("Stack.Toolbar.View must be used inside a Stack.Toolbar");
    throw error;
  } else {
    const obj = {};
    const jsx = closure_1_2().jsx;
    const NativeToolbarView = closure_1_4.NativeToolbarView;
    HermesBuiltin.arraySpread(obj, arg0);
    obj.children = arg0.children;
    return jsx(NativeToolbarView, obj);
  }
}
