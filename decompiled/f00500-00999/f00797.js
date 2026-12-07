function f797(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  let tmp4;
  let tmp7;
  const obj = { enumerable: true, get() { /* body not rendered: F5804 */ } };
  Object.defineProperty(exports, "default", obj);
  const _module = require(dependencyMap[0]);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  closure_0 = tmp4;
  const _module1 = require(dependencyMap[1]);
  const _module2 = require(dependencyMap[2]);
  if (!_module2) {
    const obj4 = { default: null };
    obj4.default = _module2;
    tmp7 = obj4;
  } else {
    tmp7 = _module2;
  }
  closure_1 = tmp7;
  class TabsHost {
    constructor(arg0) {
      RNSLog = closure_1_2.RNSLog;
      logResult = RNSLog.log("TabsHost render");
      ({ android, ios } = global);
      arraySpreadResult = HermesBuiltin.arraySpread({}, global, Object.assign({ android: 0, ios: 0 }));
      ({ nativeContainerStyle, children, direction, onTabSelected, navStateRequest } = arraySpreadResult);
      arraySpreadResult1 = HermesBuiltin.arraySpread({}, arraySpreadResult, Object.assign({ children: 0, direction: 0, nativeContainerStyle: 0, onTabSelected: 0, navStateRequest: 0 }));
      _default = closure_1_0.default;
      ref = _default.useRef(null);
      obj = { style: null, navStateRequest, onTabSelected: closure_1_3.useTabsHost({ componentNodeRef: ref, onTabSelected }).onTabSelected, nativeContainerBackgroundColor: null, ref: null };
      items = [, ];
      items[0] = closure_1_6.fillParent;
      items[1] = { direction };
      obj.style = items;
      backgroundColor = undefined;
      jsx = closure_1_4.jsx;
      _default2 = closure_1_1.default;
      if (nativeContainerStyle != null) {
        backgroundColor = nativeContainerStyle.backgroundColor;
      }
      obj.nativeContainerBackgroundColor = backgroundColor;
      obj.ref = ref;
      arraySpreadResult2 = HermesBuiltin.arraySpread(obj, arraySpreadResult1);
      prop = undefined;
      if (android != null) {
        prop = android.tabBarRespectsIMEInsets;
      }
      obj.tabBarRespectsIMEInsets = prop;
      obj.children = children;
      return jsx(_default2, obj);
    }
  }
  closure_2 = require(dependencyMap[3]);
  closure_3 = require(dependencyMap[4]);
  closure_4 = require(dependencyMap[5]);
  closure_5 = TabsHost;
  const StyleSheet = _module1.StyleSheet;
  closure_6 = StyleSheet.create({ fillParent: { flex: 1, width: "100%", height: "100%" } });
}
