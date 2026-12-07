function StackToolbarSpacer(arg0) {
  if (closure_1_3.useToolbarPlacement() > null) {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error("Stack.Toolbar.Spacer must be used inside a Stack.Toolbar");
    throw error;
  } else {
    const obj = {};
    const jsx = closure_1_2().jsx;
    const NativeToolbarSpacer = closure_1_4.NativeToolbarSpacer;
    HermesBuiltin.arraySpread(obj, arg0);
    obj.hidesSharedBackground = !arg0.sharesBackground;
    return jsx(NativeToolbarSpacer, obj);
  }
}
