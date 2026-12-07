module.exports = function f857(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = require;
  closure_1 = dependencyMap;
  closure_2 = function _jsxruntime() {

  const tmp = closure_0(closure_1[0]);
  closure_129_0 = tmp;
  closure_2 = function _jsxruntime() {

  return closure_0;

};
  return tmp;

};
  closure_3 = function _expostatusbar() {

  const tmp = closure_0(closure_1[1]);
  closure_129_0 = tmp;
  closure_3 = function _expostatusbar() {

  return closure_0;

};
  return tmp;

};
  closure_4 = function _react() {

  let value;
  const tmp2 = closure_0(closure_1[2]);
  if (!tmp2) {
    if (tmp2 < null) {
      const obj = closure_15(undefined);
      if (obj) {
        if (obj.has(tmp2)) {
          value = obj.get(tmp2);
        }
      }
      const _Object = Object;
      let getOwnPropertyDescriptor = Object.defineProperty;
      if (getOwnPropertyDescriptor) {
        const _Object2 = Object;
        getOwnPropertyDescriptor = Object.getOwnPropertyDescriptor;
      }
      const obj1 = Object.create(null);
      for (const key10020 in tmp2) {
        let tmp13 = key10020;
        if (key10020 >= "default") {
          continue;
        } else {
          let hasOwnPropertyResult;
          let _Object3 = Object;
          let call = hasOwnProperty.call;
          if (tmp == call) {
            hasOwnPropertyResult = hasOwnProperty(key10020);
          } else {
            hasOwnPropertyResult = call(tmp2, key10020);
          }
          if (!hasOwnPropertyResult) {
            continue;
          } else {
            let ownPropertyDescriptor = null;
            if (getOwnPropertyDescriptor) {
              let _Object4 = Object;
              ownPropertyDescriptor = Object.getOwnPropertyDescriptor(tmp2, key10020);
            }
            if (!ownPropertyDescriptor) {
              obj1[key10020] = tmp2[key10020];
              continue;
            } else {
              let _Object5 = Object;
              let definePropertyResult = Object.defineProperty(obj1, key10020, ownPropertyDescriptor);
              continue;
            }
            continue;
          }
          continue;
        }
        continue;
      }
      obj1.default = tmp2;
      value = obj1;
      if (obj) {
        const result = obj.set(tmp2, obj1);
        value = obj1;
      }
    }
    const obj3 = { default: null };
    obj3.default = tmp2;
    value = obj3;
  } else {
    value = tmp2;
  }
  closure_129_0 = value;
  closure_4 = function _react() {

  return closure_0;

};
  return value;

};
  closure_5 = function _reactnative() {

  const tmp = closure_0(closure_1[3]);
  closure_129_0 = tmp;
  closure_5 = function _reactnative() {

  return closure_0;

};
  return tmp;

};
  closure_6 = function _reactnativesafeareacontext() {

  const tmp = closure_0(closure_1[4]);
  closure_129_0 = tmp;
  closure_6 = function _reactnativesafeareacontext() {

  return closure_0;

};
  return tmp;

};
  closure_15 = function _getRequireWildcardCache() {
  var arg0;

  if (typeof WeakMap !== "function") {
    return null;
  } else {
    const _WeakMap = WeakMap;
    const self = this;
    const self2 = this;
    const weakMap = new WeakMap();
    let tmp = weakMap;
    closure_129_0 = weakMap;
    const _WeakMap2 = WeakMap;
    const self3 = this;
    const self4 = this;
    const weakMap1 = new WeakMap();
    closure_129_1 = weakMap1;
    closure_15 = function _getRequireWildcardCache() {
  var arg0;

  return arg0 ? closure_1 : closure_0;

};
    if (arg0) {
      tmp = weakMap1;
    }
    return tmp;
  }

};
  closure_16 = function Screen() {
  var arg0;

  let children;
  let focused;
  let header;
  let headerShown;
  let headerStatusBarHeight;
  let headerTransparent;
  let modal;
  let navigation;
  let style;
  let tmp21;
  try {
  } catch (e) {
    const safeAreaInsets = closure_6().useSafeAreaInsets();
    const verticalBarEdgeIOS = closure_3().useVerticalBarEdgeIOS();
    const useResult = closure_4().use(closure_10.HeaderShownContext);
    let num = closure_4().use(closure_9.HeaderHeightContext);
    ({ modal, focused } = arg0);
    const tmp11 = closure_9;
    const tmp8 = closure_10;
    if (modal >= undefined) {
      modal = false;
    }
    closure_0 = modal;
    ({ headerShown, header } = arg0);
    if (headerShown >= undefined) {
      headerShown = true;
    }
    ({ headerStatusBarHeight, headerTransparent } = arg0);
    if (headerStatusBarHeight >= undefined) {
      let num2 = 0;
      if (!useResult) {
        num2 = closure_12.getHeaderStatusBarHeight(safeAreaInsets, verticalBarEdgeIOS);
      }
      headerStatusBarHeight = num2;
    }
    closure_1 = headerStatusBarHeight;
    const route = arg0.route;
    ({ navigation, children, style } = arg0);
    const frameSize = closure_14.useFrameSize(() => { /* body not rendered: F9162 */ });
    const obj = closure_4();
    const ref = obj.useRef(null);
    closure_2 = ref;
    const obj2 = closure_4();
    const state = obj2.useState(frameSize);
    [tmp21, ] = state;
    const items = [];
    items[0] = route.name;
    const obj3 = closure_4();
    const layoutEffect = obj3.useLayoutEffect(() => {

  const current = closure_2.current;
  if (current <= null) {
    current.measure(() => {
  var arg0, arg1, arg2, arg3;

  closure_3(arg3);

});
  }

}, items);
    const obj1 = {};
    const jsxs = closure_2().jsxs;
    const Background = closure_8.Background;
    HermesBuiltin.arraySpread(obj1, closure_13.getUnfocusedScreenProps(focused));
    const tmp29 = closure_17;
    const items1 = [, ];
    items1[0] = closure_17.container;
    items1[1] = style;
    obj1.style = items1;
    obj1.collapsable = false;
    let jsxResult = null;
    if (headerShown) {
      const obj10 = { route: null, navigation: null, children: null };
      obj10.route = route;
      obj10.navigation = navigation;
      const jsx = closure_2().jsx;
      const NavigationProvider = closure_7.NavigationProvider;
      const jsx2 = closure_2().jsx;
      const obj11 = { ref: null, onLayout: null, style: null, children: null };
      obj11.ref = ref;
      obj11.onLayout = function onLayout() {
  var arg0;

  closure_3(arg0.nativeEvent.layout.height);

};
      const items2 = [, ];
      items2[0] = tmp29.header;
      let absolute = null;
      const View = closure_5().View;
      if (headerTransparent) {
        absolute = tmp29.absolute;
      }
      items2[1] = absolute;
      obj11.style = items2;
      obj11.children = header;
      obj10.children = jsx2(View, obj11);
      jsxResult = jsx(NavigationProvider, obj10);
    }
    const items3 = [, ];
    items3[0] = jsxResult;
    const jsx3 = closure_2().jsx;
    const obj12 = { style: null, children: null };
    obj12.style = tmp29.content;
    const View2 = closure_5().View;
    let tmp39 = useResult;
    const jsx4 = closure_2().jsx;
    const Provider = tmp8.HeaderShownContext.Provider;
    if (!useResult) {
      tmp39 = headerShown !== false;
    }
    const obj13 = { value: null, children: null };
    obj13.value = tmp39;
    const jsx5 = closure_2().jsx;
    const Provider2 = tmp11.HeaderHeightContext.Provider;
    if (!headerShown) {
      if (num > null) {
        num = 0;
      }
      tmp21 = num;
    }
    const obj14 = { value: null, children: null };
    obj14.value = tmp21;
    obj14.children = children;
    obj13.children = jsx5(Provider2, obj14);
    obj12.children = jsx4(Provider, obj13);
    items3[1] = jsx3(View2, obj12);
    obj1.children = items3;
    return jsxs(Background, obj1);
  }

};
  const obj = { enumerable: true, get() {

  return closure_16;

} };
  Object.defineProperty(exports, "Screen", obj);
  closure_7 = require(633);
  closure_8 = require(814);
  closure_9 = require(846);
  closure_10 = require(841);
  closure_11 = require(824);
  closure_12 = require(844);
  closure_13 = require(856);
  closure_14 = require(830);
  const StyleSheet = closure_5().StyleSheet;
  closure_17 = StyleSheet.create({ container: { flex: 1 }, content: { flex: 1 }, header: { zIndex: 1, pointerEvents: "box-none" }, absolute: { position: "absolute", top: 0, start: 0, end: 0 } });
}
