function TabsHost(arg0) {
  let android;
  let children;
  let direction;
  let ios;
  let nativeContainerStyle;
  let navStateRequest;
  let onTabSelected;
  const RNSLog = closure_1_2.RNSLog;
  RNSLog.log("TabsHost render");
  ({ android, ios } = arg0);
  const arraySpreadResult = HermesBuiltin.arraySpread({}, arg0, Object.assign({ android: 0, ios: 0 }));
  ({ nativeContainerStyle, children, direction, onTabSelected, navStateRequest } = arraySpreadResult);
  const _default = closure_1_0.default;
  const arraySpreadResult1 = HermesBuiltin.arraySpread({}, arraySpreadResult, Object.assign({ children: 0, direction: 0, nativeContainerStyle: 0, onTabSelected: 0, navStateRequest: 0 }));
  const ref = _default.useRef(null);
  const obj = { style: null, navStateRequest, onTabSelected: closure_1_3.useTabsHost({ componentNodeRef: ref, onTabSelected }).onTabSelected, nativeContainerBackgroundColor: null, ref: null };
  const items = [, ];
  items[0] = closure_1_6.fillParent;
  items[1] = { direction };
  obj.style = items;
  let backgroundColor;
  const jsx = closure_1_4.jsx;
  const _default2 = closure_1_1.default;
  if (nativeContainerStyle != null) {
    backgroundColor = nativeContainerStyle.backgroundColor;
  }
  obj.nativeContainerBackgroundColor = backgroundColor;
  obj.ref = ref;
  HermesBuiltin.arraySpread(obj, arraySpreadResult1);
  let prop;
  if (android != null) {
    prop = android.tabBarRespectsIMEInsets;
  }
  obj.tabBarRespectsIMEInsets = prop;
  obj.children = children;
  return jsx(_default2, obj);
}
