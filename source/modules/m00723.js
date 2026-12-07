module.exports = function f725(global, require, importDefault, importAll, module, exports, dependencyMap) {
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

  let value;
  const tmp2 = closure_0(closure_1[1]);
  if (!tmp2) {
    if (tmp2 < null) {
      const obj = closure_11(undefined);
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
  closure_3 = function _react() {

  return closure_0;

};
  return value;

};
  closure_11 = function _getRequireWildcardCache() {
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
    closure_11 = function _getRequireWildcardCache() {
  var arg0;

  return arg0 ? closure_1 : closure_0;

};
    if (arg0) {
      tmp = weakMap1;
    }
    return tmp;
  }

};
  closure_12 = function SceneView() {
  var arg0;

  let component;
  let jsxResult;
  let navigation;
  let route;
  let routeState;
  let screen;
  ({ screen, route } = arg0);
  closure_129_0 = route;
  ({ navigation, routeState } = arg0);
  closure_129_1 = routeState;
  closure_129_2 = arg0.clearOptions;
  closure_129_3 = undefined;
  closure_129_4 = undefined;
  const emitRemovalEvent = arg0.emitRemovalEvent;
  const obj = { key: route.key, options: arg0.options };
  const addOptionsGetter = closure_10.useOptionsGetters(obj).addOptionsGetter;
  closure_129_3 = addOptionsGetter;
  const obj2 = closure_3();
  const effect = obj2.useEffect(() => {

  return closure_2;

}, []);
  const useResult = closure_3().use(closure_7.NavigationFocusedRouteStateContext);
  closure_129_4 = useResult;
  let useResult1 = closure_3().use(closure_6.IsPreloadedContext);
  const tmp2 = closure_7;
  const tmp4 = closure_6;
  if (!useResult1) {
    useResult1 = route.isPreloaded === true;
  }
  const items = [, , , , ];
  items[0] = useResult;
  ({ key: arr[1], name: arr[2], params: arr[3], path: arr[4] } = route);
  const obj3 = closure_3();
  const memo = obj3.useMemo(function() {

  let obj = { routes: null };
  const items = [];
  const obj1 = { key: closure_0.key, name: closure_0.name, params: closure_0.params, path: closure_0.path };
  items[0] = obj1;
  obj.routes = items;
  closure_129_0 = obj;
  function addState() {
  var arg0;

  let first;
  if (arg0 != null) {
    first = arg0.routes[0];
  }
  if (first) {
    const obj = { routes: null };
    const obj1 = {};
    HermesBuiltin.arraySpread(obj1, first);
    obj1.state = closure_1(first.state);
    const items = [];
    items[0] = obj1;
    obj.routes = items;
    return obj;
  } else {
    return closure_0;
  }

}
  closure_129_1 = addState;
  let first;
  if (closure_4 != null) {
    first = closure_4.routes[0];
  }
  let tmp3 = obj;
  if (first) {
    const obj7 = {};
    HermesBuiltin.arraySpread(obj7, first);
    const state = first.state;
    let first1;
    if (state != null) {
      first1 = state.routes[0];
    }
    if (first1) {
      const obj8 = { routes: null };
      const obj9 = {};
      HermesBuiltin.arraySpread(obj9, first1);
      obj9.state = addState(first1.state);
      const items1 = [];
      items1[0] = obj9;
      obj8.routes = items1;
      obj = obj8;
    }
    const obj10 = { routes: null };
    obj7.state = obj;
    const items2 = [];
    items2[0] = obj7;
    obj10.routes = items2;
    tmp3 = obj10;
  }
  return tmp3;

}, items);
  const items1 = [, ];
  items1[0] = routeState;
  items1[1] = addOptionsGetter;
  const obj4 = closure_3();
  const memo1 = obj4.useMemo(() => {

  return { state: closure_1, addOptionsGetter: closure_3 };

}, items1);
  if (screen.getComponent) {
    component = screen.getComponent();
  } else {
    component = screen.component;
  }
  const obj1 = { value: useResult1, children: null };
  const jsx = closure_2().jsx;
  const IsPreloadedContext = tmp4.IsPreloadedContext;
  const obj13 = { routeKey: route.key, emitRemovalEvent, children: null };
  const jsx2 = closure_2().jsx;
  const PreventRemovalProvider = closure_4.PreventRemovalProvider;
  const obj14 = { value: memo1, children: null };
  const jsx3 = closure_2().jsx;
  const Provider = closure_8.NavigationStateContext.Provider;
  const obj15 = { value: memo, children: null };
  const jsx4 = closure_2().jsx;
  const Provider2 = tmp2.NavigationFocusedRouteStateContext.Provider;
  const jsx5 = closure_2().jsx;
  const EnsureSingleNavigator = closure_5.EnsureSingleNavigator;
  const obj16 = { name: screen.name, render: null, navigation: null, route: null, children: null };
  let children = component;
  const jsx6 = closure_2().jsx;
  const StaticContainer = closure_9.StaticContainer;
  if (!component) {
    children = screen.children;
  }
  obj16.render = children;
  obj16.navigation = navigation;
  obj16.route = route;
  if (component < undefined) {
    const obj17 = { navigation: null, route: null };
    obj17.navigation = navigation;
    obj17.route = route;
    jsxResult = closure_2().jsx(component, obj17);
  } else {
    jsxResult = null;
    if (screen.children < undefined) {
      const obj18 = { navigation: null, route: null };
      obj18.navigation = navigation;
      obj18.route = route;
      jsxResult = screen.children(obj18);
    }
  }
  obj16.children = jsxResult;
  const obj19 = { children: jsx6(StaticContainer, obj16) };
  obj15.children = jsx5(EnsureSingleNavigator, obj19);
  obj14.children = jsx4(Provider2, obj15);
  obj13.children = jsx3(Provider, obj14);
  obj1.children = jsx2(PreventRemovalProvider, obj13);
  return jsx(IsPreloadedContext, obj1);

};
  const obj = { enumerable: true, get() {

  return closure_12;

} };
  Object.defineProperty(exports, "SceneView", obj);
  closure_4 = require(630);
  closure_5 = require(724);
  closure_6 = require(631);
  closure_7 = require(725);
  closure_8 = require(717);
  closure_9 = require(726);
  closure_10 = require(727);
}
