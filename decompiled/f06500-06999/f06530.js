function convertStackToolbarButtonPropsToRNHeaderItem(arg0) {
  if (!arg0.hidden) {
    const result = closure_1_6.warnIfHeaderItemHasImage("Stack.Toolbar.Button", arg0.image);
    const obj = {};
    HermesBuiltin.arraySpread(obj, closure_1_6.convertStackHeaderSharedPropsToRNSharedHeaderItem(arg0));
    obj.type = "button";
    let fn = arg0.onPress;
    if (fn > null) {
      fn = function() { /* body not rendered: F9411 */ };
    }
    obj.onPress = fn;
    obj.selected = arg0.selected;
    return obj;
  }
}
