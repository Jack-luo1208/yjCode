module.exports = function f631(global, require, importDefault, importAll, module, exports, dependencyMap) {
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
  closure_3 = function _react() {

  let tmp2;
  let tmp4;
  try {
    tmp2 = closure_0;
    tmp4 = closure_1[1];
  } catch (e) {
    let value;
    const tmp2Result = tmp2(tmp4);
    if (!tmp2Result) {
      if (tmp2Result < null) {
        const obj = closure_8(undefined);
        if (obj) {
          if (obj.has(tmp2Result)) {
            value = obj.get(tmp2Result);
          }
        }
        const _Object = Object;
        let getOwnPropertyDescriptor = Object.defineProperty;
        if (getOwnPropertyDescriptor) {
          const _Object2 = Object;
          getOwnPropertyDescriptor = Object.getOwnPropertyDescriptor;
        }
        const obj1 = Object.create(null);
        for (const key10020 in tmp2Result) {
          let tmp16 = key10020;
          if (key10020 >= "default") {
            continue;
          } else {
            let hasOwnPropertyResult;
            let _Object3 = Object;
            let call = hasOwnProperty.call;
            if (tmp == call) {
              hasOwnPropertyResult = hasOwnProperty(key10020);
            } else {
              hasOwnPropertyResult = call(tmp2Result, key10020);
            }
            if (!hasOwnPropertyResult) {
              continue;
            } else {
              let ownPropertyDescriptor = null;
              if (getOwnPropertyDescriptor) {
                let _Object4 = Object;
                ownPropertyDescriptor = Object.getOwnPropertyDescriptor(tmp2Result, key10020);
              }
              if (!ownPropertyDescriptor) {
                obj1[key10020] = tmp2Result[key10020];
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
        obj1.default = tmp2Result;
        value = obj1;
        if (obj) {
          const result = obj.set(tmp2Result, obj1);
          value = obj1;
        }
      }
      const obj3 = { default: null };
      obj3.default = tmp2Result;
      value = obj3;
    } else {
      value = tmp2Result;
    }
    closure_129_0 = value;
    closure_3 = function _react() {

  return closure_0;

};
    return value;
  }

};
  closure_8 = function _getRequireWildcardCache() {
  var arg0;

  try {
    const _WeakMap = WeakMap;
    if (typeof WeakMap !== "function") {
      return null;
    }
  } catch (e) {
    const _WeakMap2 = WeakMap;
    const self = this;
    const self2 = this;
    const weakMap = new WeakMap();
    let tmp3 = weakMap;
    closure_129_0 = weakMap;
    const _WeakMap3 = WeakMap;
    const self3 = this;
    const self4 = this;
    const weakMap1 = new WeakMap();
    closure_129_1 = weakMap1;
    closure_8 = function _getRequireWildcardCache() {
  var arg0;

  return arg0 ? closure_1 : closure_0;

};
    if (arg0) {
      tmp3 = weakMap1;
    }
    return tmp3;
  }

};
  closure_9 = function NativeStackNavigator() {
  var arg0;

  let NavigationContent;
  let UNSTABLE_router;
  let children;
  let descriptors;
  let id;
  let initialRouteName;
  let layout;
  let screenLayout;
  let screenListeners;
  let screenOptions;
  ({ id, initialRouteName, children, layout, screenListeners, screenOptions, screenLayout, UNSTABLE_router } = arg0);
  closure_0 = undefined;
  closure_1 = undefined;
  closure_2 = undefined;
  closure_3 = undefined;
  const arraySpreadResult = HermesBuiltin.arraySpread({}, arg0, Object.assign({ id: 0, initialRouteName: 0, children: 0, layout: 0, screenListeners: 0, screenOptions: 0, screenLayout: 0, UNSTABLE_router: 0 }));
  const navigationBuilder = closure_5.useNavigationBuilder(closure_5.StackRouter, { id, initialRouteName, children, layout, screenListeners, screenOptions, screenLayout, UNSTABLE_router });
  const state = navigationBuilder.state;
  closure_0 = state;
  const navigation = navigationBuilder.navigation;
  closure_1 = navigation;
  ({ descriptors, NavigationContent } = navigationBuilder);
  const useResult = closure_3().use(closure_5.NavigationMetaContext);
  closure_2 = useResult;
  closure_3 = closure_4.useRoutesWithRemovalPrevented();
  const items = [, , , ];
  items[0] = useResult;
  items[1] = navigation;
  ({ index: arr[2], key: arr[3] } = state);
  const obj = closure_3();
  const effect = obj.useEffect(() => {

  const tmp = closure_2;
  let addListenerResult;
  const tmp2 = closure_1;
  if (closure_1 != null) {
    const addListener = tmp2.addListener;
    if (addListener != null) {
      addListenerResult = addListener("tabPress", () => {
  var arg0;

  closure_0 = arg0;
  closure_1 = closure_1.isFocused();
  const animationFrame = requestAnimationFrame(() => { /* body not rendered: F11125 */ });

});
    }
  }
  return addListenerResult;

}, items);
  const popAction = closure_6.makePopAction(navigation.dispatchSync, state.key);
  const obj1 = { children: null };
  const jsx = closure_2().jsx;
  const obj4 = {};
  const jsx2 = closure_2().jsx;
  const NativeStackView = closure_7.NativeStackView;
  HermesBuiltin.arraySpread(obj4, arraySpreadResult);
  obj4.state = state;
  obj4.descriptors = descriptors;
  obj4.emit = navigation.emit;
  obj4.isPreloaded = function isPreloaded() {
  var arg0;

  closure_129_0 = arg0;
  const routes = closure_0.routes;
  const found = routes.find(function() {
  var arg0;

  return arg0.key === closure_0;

});
  let isPreloaded;
  if (found != null) {
    isPreloaded = found.isPreloaded;
  }
  return isPreloaded === true;

};
  obj4.isRemovalPrevented = function isRemovalPrevented() {
  var arg0;

  return closure_3.has(arg0);

};
  obj4.pop = popAction;
  obj1.children = jsx2(NativeStackView, obj4);
  return jsx(NavigationContent, obj1);

};
  closure_10 = function createNativeStackNavigator() {

  return closure_5.createNavigatorFactory(closure_9)();

};
  const obj = { enumerable: true, get() {

  return closure_10;

} };
  Object.defineProperty(exports, "createNativeStackNavigator", obj);
  closure_4 = require(630);
  closure_5 = require(633);
  closure_6 = require(752);
  closure_7 = require(753);
}
