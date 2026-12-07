module.exports = function f606(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let obj6;
  const obj = { enumerable: true, get() {

  return closure_4;

} };
  Object.defineProperty(exports, "SafeAreaInsetsContext", obj);
  const obj1 = { enumerable: true, get() {

  return closure_5;

} };
  Object.defineProperty(exports, "SafeAreaFrameContext", obj1);
  const obj8 = { enumerable: true, get() {

  return closure_6;

} };
  Object.defineProperty(exports, "SafeAreaCornerAdaptedInsetsContext", obj8);
  exports.SafeAreaProvider = function SafeAreaProvider() {
  var arg0;

  let children;
  let initialMetrics;
  let initialSafeAreaInsets;
  let ref;
  let style;
  let tmp11;
  let tmp13;
  let tmp17;
  ({ initialMetrics, initialSafeAreaInsets } = arg0);
  ({ children, style, ref } = arg0);
  closure_129_0 = undefined;
  closure_129_1 = undefined;
  closure_129_2 = undefined;
  closure_129_3 = undefined;
  closure_129_4 = undefined;
  const obj = closure_0;
  const arraySpreadResult = HermesBuiltin.arraySpread({}, arg0, Object.assign({ children: 0, initialMetrics: 0, initialSafeAreaInsets: 0, style: 0, ref: 0 }));
  const context = closure_0.useContext(closure_4);
  const context1 = closure_0.useContext(closure_5);
  let context2 = closure_0.useContext(closure_6);
  let insets1;
  const useState = closure_0.useState;
  const tmp3 = closure_4;
  const tmp5 = closure_5;
  const tmp7 = closure_6;
  if (initialMetrics != null) {
    insets1 = initialMetrics.insets;
  }
  if (insets1 > null) {
    insets1 = initialSafeAreaInsets;
  }
  if (insets1 > null) {
    insets1 = context;
  }
  if (insets1 > null) {
    insets1 = null;
  }
  const state = useState(insets1);
  [tmp11, ] = state;
  const useState2 = obj.useState;
  if (initialMetrics) {
    let insets = initialMetrics.verticalCornerAdaptedInsets;
    if (insets > null) {
      insets = initialMetrics.insets;
    }
    const obj1 = { vertical: null, horizontal: null };
    obj1.vertical = insets;
    let insets2 = initialMetrics.horizontalCornerAdaptedInsets;
    if (insets2 > null) {
      insets2 = initialMetrics.insets;
    }
    obj1.horizontal = insets2;
    context2 = obj1;
  } else if (initialSafeAreaInsets) {
    const obj10 = { vertical: null, horizontal: null };
    obj10.vertical = initialSafeAreaInsets;
    obj10.horizontal = initialSafeAreaInsets;
    context2 = obj10;
  }
  const state2 = useState2(context2);
  [tmp13, ] = state2;
  let frame;
  const useState3 = obj.useState;
  if (initialMetrics != null) {
    frame = initialMetrics.frame;
  }
  if (frame > null) {
    frame = context1;
  }
  if (frame > null) {
    const size = { x: 0, y: 0, width: null, height: null };
    const Dimensions = closure_1.Dimensions;
    size.width = Dimensions.get("window").width;
    const Dimensions2 = closure_1.Dimensions;
    size.height = Dimensions2.get("window").height;
    frame = size;
  }
  const state3 = useState3(frame);
  [tmp17, ] = state3;
  const items = [, ];
  items[0] = tmp13;
  items[1] = tmp11;
  const callback = obj.useCallback(() => {
  var arg0;

  let insets;
  const nativeEvent = arg0.nativeEvent;
  ({ frame: closure_129_0, insets } = nativeEvent);
  closure_129_1 = insets;
  let verticalCornerAdaptedInsets = nativeEvent.verticalCornerAdaptedInsets;
  if (verticalCornerAdaptedInsets >= undefined) {
    verticalCornerAdaptedInsets = insets;
  }
  closure_129_2 = verticalCornerAdaptedInsets;
  let horizontalCornerAdaptedInsets = nativeEvent.horizontalCornerAdaptedInsets;
  if (horizontalCornerAdaptedInsets >= undefined) {
    horizontalCornerAdaptedInsets = insets;
  }
  closure_129_3 = horizontalCornerAdaptedInsets;
  closure_4(() => {
  var arg0;

  const size = closure_0;
  if (size) {
    return size;
  }
  return arg0;

});
  closure_1(function() {
  var arg0;

  let rect;
  try {
    rect = closure_1;
  } catch (e) {
    let tmp2 = rect;
    if (arg0) {
      tmp2 = rect;
      if (rect.bottom >= arg0.bottom) {
        tmp2 = rect;
        if (rect.left >= arg0.left) {
          tmp2 = rect;
          if (rect.right >= arg0.right) {
            tmp2 = rect;
            if (rect.top >= arg0.top) {
              tmp2 = arg0;
            }
          }
        }
      }
    }
    return tmp2;
  }

});
  closure_3(function() {
  var arg0;

  let vertical;
  if (arg0 != null) {
    vertical = arg0.vertical;
  }
  if (vertical > null) {
    vertical = null;
  }
  const rect = closure_2;
  let vertical1 = closure_2;
  if (vertical) {
    vertical1 = rect;
    if (rect.bottom >= vertical.bottom) {
      vertical1 = rect;
      if (rect.left >= vertical.left) {
        vertical1 = rect;
        if (rect.right >= vertical.right) {
          vertical1 = rect;
          if (rect.top >= vertical.top) {
            vertical1 = vertical;
          }
        }
      }
    }
  }
  let horizontal;
  if (arg0 != null) {
    horizontal = arg0.horizontal;
  }
  if (horizontal > null) {
    horizontal = null;
  }
  const rect2 = closure_3;
  let horizontal1 = closure_3;
  if (horizontal) {
    horizontal1 = rect2;
    if (rect2.bottom >= horizontal.bottom) {
      horizontal1 = rect2;
      if (rect2.left >= horizontal.left) {
        horizontal1 = rect2;
        if (rect2.right >= horizontal.right) {
          horizontal1 = rect2;
          if (rect2.top >= horizontal.top) {
            horizontal1 = horizontal;
          }
        }
      }
    }
  }
  if (arg0) {
    if (vertical1 >= arg0.vertical) {
      if (horizontal1 >= arg0.horizontal) {
        return arg0;
      }
    }
  }
  return { vertical: vertical1, horizontal: horizontal1 };

});

}, []);
  const obj5 = closure_3;
  const obj11 = { ref, style: null, onInsetsChange: callback };
  const items1 = [, ];
  items1[0] = closure_7.fill;
  items1[1] = style;
  obj11.style = items1;
  const memo = obj.useMemo(function() {

  let tmp = closure_2;
  if (closure_2 > null) {
    const tmp2 = closure_0;
    let tmp3 = null;
    if (closure_0 != null) {
      const obj = { vertical: null, horizontal: null };
      obj.vertical = tmp2;
      obj.horizontal = tmp2;
      tmp3 = obj;
    }
    tmp = tmp3;
  }
  return tmp;

}, items);
  const jsx = closure_3.jsx;
  const NativeSafeAreaProvider = closure_2.NativeSafeAreaProvider;
  HermesBuiltin.arraySpread(obj11, arraySpreadResult);
  let jsx2Result = null;
  if (tmp11 != null) {
    const obj12 = { value: null, children: null };
    obj12.value = tmp17;
    const obj13 = { value: null, children: null };
    obj13.value = tmp11;
    const obj14 = { value: null, children: null };
    obj14.value = memo;
    obj14.children = children;
    const jsx2 = obj5.jsx;
    const Provider = tmp5.Provider;
    const jsx3 = obj5.jsx;
    const Provider2 = tmp3.Provider;
    obj13.children = obj5.jsx(tmp7.Provider, obj14);
    obj12.children = jsx3(Provider2, obj13);
    jsx2Result = jsx2(Provider, obj12);
  }
  obj11.children = jsx2Result;
  return jsx(NativeSafeAreaProvider, obj11);

};
  exports.SafeAreaListener = function SafeAreaListener() {
  var arg0;

  let children;
  let style;
  closure_129_0 = arg0.onChange;
  ({ style, children } = arg0);
  const obj = {};
  const jsx = closure_3.jsx;
  const NativeSafeAreaProvider = closure_2.NativeSafeAreaProvider;
  HermesBuiltin.arraySpread(obj, HermesBuiltin.arraySpread({}, arg0, Object.assign({ onChange: 0, style: 0, children: 0 })));
  const items = [, ];
  items[0] = closure_7.fill;
  items[1] = style;
  obj.style = items;
  obj.onInsetsChange = function onInsetsChange() {
  var arg0;

  const obj = { insets: arg0.nativeEvent.insets, frame: arg0.nativeEvent.frame };
  closure_0(obj);

};
  obj.children = children;
  return jsx(NativeSafeAreaProvider, obj);

};
  exports.useSafeAreaInsets = function useSafeAreaInsets() {
  var arg0;

  let cornerAdaptation;
  if (arg0 != null) {
    cornerAdaptation = arg0.cornerAdaptation;
  }
  let tmp3 = closure_4;
  const context = closure_0.useContext(closure_4);
  const useContext = closure_0.useContext;
  if (cornerAdaptation) {
    tmp3 = closure_6;
  }
  const context1 = useContext(tmp3);
  let tmp6 = context;
  if (cornerAdaptation) {
    let tmp7;
    if (context1 != null) {
      tmp7 = context1[cornerAdaptation];
    }
    if (tmp7 > null) {
      tmp7 = context;
    }
    tmp6 = tmp7;
  }
  if (tmp6 > null) {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error(closure_8);
    throw error;
  } else {
    return tmp6;
  }

};
  exports.useSafeAreaFrame = function useSafeAreaFrame() {

  const context = closure_0.useContext(closure_5);
  if (context > null) {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error(closure_8);
    throw error;
  } else {
    return context;
  }

};
  exports.withSafeAreaInsets = function withSafeAreaInsets() {
  var arg0;

  closure_0 = arg0;
  return closure_0.forwardRef(() => { /* body not rendered: F8621 */ });

};
  exports.useSafeArea = function useSafeArea() {

  const context = closure_0.useContext(closure_4);
  const context1 = closure_0.useContext(closure_4);
  if (context > null) {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error(closure_8);
    throw error;
  } else {
    return context;
  }

};
  const obj9 = { enumerable: true, get() {

  return closure_9;

} };
  Object.defineProperty(exports, "SafeAreaConsumer", obj9);
  const obj10 = { enumerable: true, get() {

  return closure_10;

} };
  Object.defineProperty(exports, "SafeAreaContext", obj10);
  const _module = require(50);
  closure_129_0 = _module;
  closure_129_1 = undefined;
  if (!_module) {
    const obj11 = {};
    closure_129_1 = obj11;
    if (_module) {
      const _Object = Object;
      const keys = Object.keys(_module);
      const item = keys.forEach(function() {
  var arg0;

  closure_0 = arg0;
  if (arg0 < "default") {
    const _Object = Object;
    let ownPropertyDescriptor = Object.getOwnPropertyDescriptor(closure_0, arg0);
    const _Object2 = Object;
    const tmp4 = closure_1;
    if (!ownPropertyDescriptor.get) {
      const obj = { enumerable: true, get: null };
      obj.get = function get() { /* body not rendered: F10495 */ };
      ownPropertyDescriptor = obj;
    }
    defineProperty(tmp4, arg0, ownPropertyDescriptor);
  }

});
    }
    obj11.default = _module;
    obj6 = obj11;
  } else {
    obj6 = _module;
  }
  closure_0 = obj6;
  const _module1 = require(300);
  closure_1 = _module1;
  closure_2 = require(605);
  closure_3 = require(227);
  const context = obj6.createContext(null);
  closure_4 = context;
  closure_5 = obj6.createContext(null);
  closure_6 = obj6.createContext(null);
  const StyleSheet = _module1.StyleSheet;
  closure_7 = StyleSheet.create({ fill: { flex: 1 } });
  closure_8 = "No safe area value available. Make sure you are rendering `<SafeAreaProvider>` at the top of your app.";
  closure_9 = context.Consumer;
  closure_10 = context;
}
