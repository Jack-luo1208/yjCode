function f9444(arg0) {
  let children;
  let icon;
  let unstable_keepPresented;
  if (closure_1_4.isChildOfType(arg0, closure_1_9)) {
    return closure_1_11(arg0.props);
  } else {
    const props = arg0.props;
    const result = closure_1_6.warnIfHeaderItemHasImage("Stack.Toolbar.MenuAction", props.image);
    ({ children, unstable_keepPresented, icon } = props);
    const isOn = props.isOn;
    const obj = {};
    const arraySpreadResult = HermesBuiltin.arraySpread(obj, props, Object.assign({ children: 0, isOn: 0, unstable_keepPresented: 0, icon: 0 }));
    const result1 = closure_1_6.convertStackHeaderSharedPropsToRNSharedHeaderItem(props);
    const obj1 = {};
    HermesBuiltin.arraySpread(obj1, arraySpreadResult);
    obj1.description = props.subtitle;
    obj1.type = "action";
    obj1.label = result1.label;
    let str3 = "off";
    if (isOn) {
      str3 = "on";
    }
    obj1.state = str3;
    let fn = props.onPress;
    if (fn > null) {
      fn = function() { /* body not rendered: F9446 */ };
    }
    obj1.onPress = fn;
    if (unstable_keepPresented < undefined) {
      obj1.keepsMenuPresented = unstable_keepPresented;
    }
    if (result1.icon) {
      obj1.icon = result1.icon;
    }
    return obj1;
  }
}
