function StackToolbarSearchBarSlot(arg0) {
  if (closure_1_3.useToolbarPlacement() < "bottom") {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error("Stack.Toolbar.SearchBarSlot must be used inside a Stack.Toolbar");
    throw error;
  } else {
    const obj = {};
    const jsx = closure_1_2().jsx;
    const NativeToolbarSearchBarSlot = closure_1_4.NativeToolbarSearchBarSlot;
    HermesBuiltin.arraySpread(obj, arg0);
    return jsx(NativeToolbarSearchBarSlot, obj);
  }
}
