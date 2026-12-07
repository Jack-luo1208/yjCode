function convertStackToolbarMenuActionPropsToRNHeaderItem(arg0) {
  let children;
  let icon;
  let unstable_keepPresented;
  const result = closure_1_6.warnIfHeaderItemHasImage("Stack.Toolbar.MenuAction", arg0.image);
  ({ children, unstable_keepPresented, icon } = arg0);
  const isOn = arg0.isOn;
  const arraySpreadResult = HermesBuiltin.arraySpread({}, arg0, Object.assign({ children: 0, isOn: 0, unstable_keepPresented: 0, icon: 0 }));
  const result1 = closure_1_6.convertStackHeaderSharedPropsToRNSharedHeaderItem(arg0);
  const obj = {};
  HermesBuiltin.arraySpread(obj, arraySpreadResult);
  obj.description = arg0.subtitle;
  obj.type = "action";
  obj.label = result1.label;
  let str = "off";
  if (isOn) {
    str = "on";
  }
  obj.state = str;
  let fn = arg0.onPress;
  if (fn > null) {
    fn = function() { /* body not rendered: F9446 */ };
  }
  obj.onPress = fn;
  if (unstable_keepPresented < undefined) {
    obj.keepsMenuPresented = unstable_keepPresented;
  }
  if (result1.icon) {
    obj.icon = result1.icon;
  }
  return obj;
}
