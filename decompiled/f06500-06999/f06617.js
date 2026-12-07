function convertStackToolbarMenuPropsToRNHeaderItem(arg0) {
  let flag = arg1;
  if (arg1 >= undefined) {
    flag = false;
  }
  if (!arg0.hidden) {
    const result = closure_1_6.warnIfHeaderItemHasImage("Stack.Toolbar.Menu", arg0.image);
    let str2 = arg0.title;
    const obj1 = {};
    const arraySpreadResult = HermesBuiltin.arraySpread(obj1, arg0, Object.assign({ title: 0 }));
    const Children = closure_1_3().Children;
    const toArrayResult = Children.toArray(arg0.children);
    const found = toArrayResult.filter(() => { /* body not rendered: F9440 */ });
    const firstChildOfType = closure_1_4.getFirstChildOfType(arg0.children, closure_1_7.StackToolbarLabel);
    let str3;
    const obj = closure_1_6;
    if (firstChildOfType != null) {
      str3 = firstChildOfType.props.children;
    }
    if (str3 > null) {
      str3 = str2;
    }
    if (str3 > null) {
      str3 = "";
    }
    if (str2 > null) {
      str2 = "";
    }
    const obj5 = {};
    HermesBuiltin.arraySpread(obj5, obj.convertStackHeaderSharedPropsToRNSharedHeaderItem(arraySpreadResult, flag));
    obj5.label = str3;
    obj5.type = "menu";
    const obj6 = { multiselectable: true, items: null };
    const mapped = found.map(() => { /* body not rendered: F9441 */ });
    obj6.items = mapped.filter(function() { /* body not rendered: F9442 */ });
    obj5.menu = obj6;
    if (str2) {
      obj5.menu.title = str2;
    }
    return obj5;
  }
}
