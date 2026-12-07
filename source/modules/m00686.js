module.exports = function f688(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp4;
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
      const obj = closure_31(undefined);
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
  closure_31 = function _getRequireWildcardCache() {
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
    closure_31 = function _getRequireWildcardCache() {
  var arg0;

  return arg0 ? closure_1 : closure_0;

};
    if (arg0) {
      tmp = weakMap1;
    }
    return tmp;
  }

};
  closure_35 = function useNavigationBuilder() {
  var arg0, arg1;

  let activityEnabled;
  let addListener;
  let children;
  let listeners;
  let screenLayout;
  let screenOptions;
  try {
  } catch (e) {
    closure_0 = arg0;
    let obj = arg2;
    if (arg2 >= undefined) {
      obj = {};
    }
    let num = obj.activityDefaultThreshold;
    if (num >= undefined) {
      num = 1;
    }
    closure_1 = undefined;
    closure_2 = undefined;
    closure_3 = undefined;
    closure_4 = undefined;
    closure_5 = undefined;
    closure_6 = undefined;
    closure_7 = undefined;
    closure_8 = undefined;
    closure_9 = undefined;
    closure_10 = undefined;
    closure_11 = undefined;
    closure_12 = undefined;
    closure_13 = undefined;
    closure_14 = undefined;
    closure_15 = undefined;
    closure_16 = undefined;
    closure_17 = undefined;
    closure_18 = undefined;
    closure_19 = undefined;
    closure_20 = undefined;
    closure_21 = undefined;
    closure_22 = undefined;
    const registerNavigator = closure_30.useRegisterNavigator();
    const routeNode = closure_4.useRouteNode();
    closure_1 = routeNode;
    closure_2 = closure_7.useEnqueueRoutingIntent();
    ({ layout: closure_3, screenListeners: closure_4, UNSTABLE_router: closure_5 } = arg1);
    ({ children, activityEnabled, screenOptions, screenLayout } = arg1);
    const obj1 = {};
    closure_6 = HermesBuiltin.arraySpread(obj1, arg1, Object.assign({ children: 0, activityEnabled: 0, layout: 0, screenOptions: 0, screenLayout: 0, screenListeners: 0, UNSTABLE_router: 0 }));
    if (typeof closure_34 !== "function") {
      const merged = Object.assign();
    }
    const Children = closure_3().Children;
    const toArrayResult = Children.toArray(children);
    const reduced = toArrayResult.reduce(() => { /* body not rendered: F8822 */ }, []);
    closure_7 = reduced;
    const lazyValue = closure_27.useLazyValue(function() {

  const tmp2 = closure_6;
  if (closure_6.initialRouteName <= null) {
    if (closure_7.every(() => {
  var arg0;

  return arg0.props.name !== closure_6.initialRouteName;

})) {
      const _HermesInternal = HermesInternal;
      const self = this;
      const self2 = this;
      const error = new Error("Couldn't find a screen named '" + tmp2.initialRouteName + "' to use as 'initialRouteName'.");
      throw error;
    }
  }
  const tmp4 = closure_0(tmp2);
  if (closure_5 <= null) {
    const tmp5 = closure_5(tmp4);
    const obj = {};
    HermesBuiltin.arraySpread(obj, tmp4);
    HermesBuiltin.arraySpread(obj, tmp5);
    return obj;
  } else {
    return tmp4;
  }

});
    closure_8 = lazyValue;
    const reduced1 = reduced.reduce(function() { /* body not rendered: F8810 */ }, {});
    closure_9 = reduced1;
    const mapped = reduced.map(() => { /* body not rendered: F8811 */ });
    closure_10 = mapped;
    closure_11 = mapped.reduce(() => {
  var arg0, arg1;

  const obj = { [arg1]: closure_9[arg1].props.getId };
  return Object.assign(arg0, obj);

}, {});
    if (mapped.length) {
      const joined = mapped.join("\0");
      const state = closure_3().use(closure_14.NavigationStateContext).state;
      const useResult = closure_3().use(closure_16.RootNavigationStateContext);
      ({ resetNavigator: closure_12, handleAction: closure_13 } = closure_3().use(closure_11.NavigationBuilderContext));
      const useResult1 = closure_3().use(closure_11.NavigationBuilderContext);
      if (state < undefined) {
        if (state.stale >= false) {
          if (typeof state.key === "string") {
            const _Array = Array;
            if (Array.isArray(state.routeNames)) {
              let tmp28 = state;
              if (useResult) {
                let findStateByKeyResult = closure_8.findStateByKey(useResult, state.key);
                if (findStateByKeyResult > null) {
                  findStateByKeyResult = state;
                }
                tmp28 = findStateByKeyResult;
              }
              let tmp31 = tmp28.type !== undefined;
              if (tmp31) {
                tmp31 = tmp28.type !== lazyValue.type;
              }
              closure_14 = tmp31;
              let resetNavigatorStateResult = tmp28;
              if (tmp31) {
                resetNavigatorStateResult = closure_8.resetNavigatorState(tmp28, lazyValue.type);
              }
              closure_15 = resetNavigatorStateResult;
              const items = [, , ];
              items[0] = resetNavigatorStateResult;
              items[1] = joined;
              items[2] = lazyValue;
              const obj3 = closure_3();
              const memo = obj3.useMemo(function() { /* body not rendered: F8813 */ }, items);
              closure_16 = memo;
              const defaultResult = closure_9.default(() => {
  var arg0, arg1;

  const obj = { routeNames: closure_10, routeGetIdList: closure_11 };
  return closure_8.getStateForAction(arg0, arg1, obj);

});
              closure_17 = defaultResult;
              const eventEmitter = closure_23.useEventEmitter(() => {
  var arg0;

  let flag;
  let tmp3;
  closure_0 = arg0;
  const items = [];
  const routes = closure_16.routes;
  if (arg0.target) {
    const found = routes.find(function() {
  var arg0;

  try {
  } catch (e) {
    return arg0.key === closure_0.target;
  }

});
    closure_1 = found;
    let flag2 = false;
    let tmp15 = found;
    if (!tmp15) {
      flag2 = false;
      tmp15 = found;
      if (tmp14) {
        const obj = { key: null, name: null };
        ({ target: obj.key, target: obj.name } = arg0);
        closure_1 = obj;
        flag2 = true;
        tmp15 = obj;
      }
    }
    let name;
    if (tmp15 != null) {
      name = tmp15.name;
    }
    flag = flag2;
    tmp3 = tmp15;
    if (name) {
      items.push(tmp15.name);
      flag = flag2;
      tmp3 = tmp15;
    }
  } else {
    closure_1 = routes[tmp2.index];
    const push = items.push;
    const _Object = Object;
    const keys = Object.keys(closure_9);
    const items1 = [];
    HermesBuiltin.applyArguments(keys.filter(function() {
  var arg0;

  let name;
  if (closure_1 != null) {
    name = closure_1.name;
  }
  return name === arg0;

}), 0);
    HermesBuiltin.applyWithNewTarget(items1, items);
    flag = false;
  }
  if (tmp3 <= null) {
    let tmp20;
    if (flag) {
      const obj1 = {};
      HermesBuiltin.arraySpread(obj1, tmp3);
      obj1.key = undefined;
      tmp20 = closure_21(obj1);
    } else {
      tmp20 = closure_22[tmp3.key];
    }
    closure_2 = tmp20.navigation;
    const items2 = [];
    const concat = items2.concat;
    const items3 = [];
    items3[0] = closure_4;
    HermesBuiltin.applyArguments(items.map(function() {
  var arg0;

  return closure_9[arg0].props.listeners;

}), 1);
    const items4 = [];
    HermesBuiltin.applyArguments(items3.map(() => {
  var arg0;

  let tmp = arg0;
  if (typeof arg0 === "function") {
    const obj = { route: null, navigation: null };
    obj.route = closure_1;
    obj.navigation = closure_2;
    tmp = arg0(obj);
  }
  closure_0 = tmp;
  let mapped;
  if (tmp) {
    const _Object = Object;
    const keys = Object.keys(tmp);
    const found = keys.filter(() => {
  var arg0;

  return arg0 === closure_0.type;

});
    mapped = found.map(() => {
  var arg0;

  let tmp2;
  if (closure_0 != null) {
    tmp2 = tmp[arg0];
  }
  return tmp2;

});
  }
  return mapped;

}), 0);
    const applyWithNewTargetResult1 = HermesBuiltin.applyWithNewTarget(items4, items2);
    const found1 = applyWithNewTargetResult1.filter(() => { /* body not rendered: F10606 */ });
    const item = found1.forEach(() => {
  var arg0;

  let tmp;
  if (arg0 != null) {
    tmp = arg0(closure_0);
  }
  return tmp;

});
  }

});
              closure_18 = eventEmitter;
              const obj13 = { state: null, emitter: null };
              obj13.state = memo;
              obj13.emitter = eventEmitter;
              const focusEvents = closure_24.useFocusEvents(obj13);
              const childListeners = closure_19.useChildListeners();
              ({ listeners, addListener } = childListeners);
              const defaultResult1 = closure_9.default(function() {
  var arg0;

  return closure_13(arg0, closure_15.key);

});
              const items1 = [, , ];
              items1[0] = defaultResult;
              items1[1] = routeNode;
              items1[2] = lazyValue;
              const obj5 = closure_3();
              const registerRouter = closure_6.useRegisterRouter(resetNavigatorStateResult.key, obj5.useMemo(() => {

  const obj = { reduce: closure_17, shouldActionChangeFocus: closure_8.shouldActionChangeFocus, getStateForRouteFocus() {
  var arg0, arg1;

  return closure_8.getStateForRouteFocus(arg0, arg1);

}, getBrowserHistoryForRouteFocus() {
  var arg0, arg1, arg2;

  const getBrowserHistoryForRouteFocus = closure_8.getBrowserHistoryForRouteFocus;
  let browserHistoryForRouteFocus;
  if (getBrowserHistoryForRouteFocus != null) {
    browserHistoryForRouteFocus = getBrowserHistoryForRouteFocus(arg0, arg1, arg2);
  }
  return browserHistoryForRouteFocus;

}, routeNode: null };
  const tmp = closure_1;
  obj.routeNode = tmp;
  return obj;

}, items1));
              const clientLayoutEffect = closure_20.useClientLayoutEffect(() => {

  const tmp = closure_14;
  if (tmp) {
    closure_12(closure_15.key, closure_8.type);
  }

});
              const obj6 = closure_3();
              closure_19 = obj6.useRef(undefined);
              const clientLayoutEffect1 = closure_20.useClientLayoutEffect(function() { /* body not rendered: F8819 */ });
              const obj14 = { id: null, handleAction: null, state: null, emitter: null, router: null };
              obj14.id = arg1.id;
              obj14.handleAction = defaultResult1;
              obj14.state = resetNavigatorStateResult;
              obj14.emitter = eventEmitter;
              obj14.router = lazyValue;
              const navigationHelpers = closure_28.useNavigationHelpers(obj14);
              closure_20 = navigationHelpers;
              const items2 = [, ];
              items2[0] = eventEmitter;
              items2[1] = memo;
              const obj8 = closure_3();
              const effect = obj8.useEffect(() => {

  const obj = { type: "state", data: null };
  const obj1 = { state: closure_16 };
  obj.data = obj1;
  closure_18.emit(obj);

}, items2);
              const obj15 = { navigation: null, focusedListeners: null };
              obj15.navigation = navigationHelpers;
              obj15.focusedListeners = listeners.focus;
              const focusedListenersChildrenAdapter = closure_25.useFocusedListenersChildrenAdapter(obj15);
              const obj16 = { routes: null, routeNames: null, screens: null, activityEnabled: null, activityDefaultThreshold: null, navigation: null, screenOptions: null, screenLayout: null, state: null, addListener: null, router: null, emitter: null };
              ({ routes: obj10.routes, routeNames: obj10.routeNames } = memo);
              obj16.screens = reduced1;
              obj16.activityEnabled = activityEnabled;
              obj16.activityDefaultThreshold = num;
              obj16.navigation = navigationHelpers;
              obj16.screenOptions = screenOptions;
              obj16.screenLayout = screenLayout;
              obj16.state = resetNavigatorStateResult;
              obj16.addListener = addListener;
              obj16.router = lazyValue;
              obj16.emitter = eventEmitter;
              const descriptors1 = closure_22.useDescriptors(obj16);
              const describe = descriptors1.describe;
              closure_21 = describe;
              const descriptors = descriptors1.descriptors;
              closure_22 = descriptors;
              const obj17 = { state: null, descriptors: null };
              obj17.state = memo;
              obj17.descriptors = descriptors;
              const currentRender = closure_21.useCurrentRender(obj17);
              const obj18 = { state: null, navigation: null, describe: null, descriptors: null, NavigationContent: null };
              obj18.state = memo;
              obj18.navigation = navigationHelpers;
              obj18.describe = describe;
              obj18.descriptors = descriptors;
              obj18.NavigationContent = closure_5.useComponent(() => { /* body not rendered: F8821 */ });
              return obj18;
            }
          }
        }
      }
      const _Error2 = Error;
      const self3 = this;
      const self4 = this;
      const error = new Error("A navigator received a missing, partial, or incompatible navigation state. Navigation state is created globally now, so the container must provide a complete seeded state for every mounted navigator.");
      throw error;
    } else {
      const _Error = Error;
      const self = this;
      const self2 = this;
      const error1 = new Error("Couldn't find any screens for the navigator. Have you defined any screens as its children?");
      throw error1;
    }
  }

};
  const obj = { enumerable: true, get() {

  return closure_35;

} };
  Object.defineProperty(exports, "useNavigationBuilder", obj);
  closure_4 = require(612);
  closure_5 = require(687);
  closure_6 = require(688);
  closure_7 = require(689);
  closure_8 = require(714);
  const _module = require(715);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  closure_9 = tmp4;
  closure_10 = require(657);
  closure_11 = require(716);
  closure_12 = require(675);
  closure_13 = require(676);
  closure_14 = require(717);
  closure_15 = require(677);
  closure_16 = require(718);
  closure_17 = require(658);
  closure_18 = require(652);
  const _module1 = require(683);
  closure_19 = require(719);
  closure_20 = require(632);
  closure_21 = require(720);
  closure_22 = require(721);
  closure_23 = require(729);
  closure_24 = require(730);
  closure_25 = require(731);
  closure_26 = require(679);
  closure_27 = require(732);
  closure_28 = require(733);
  closure_29 = require(734);
  closure_30 = require(735);
  closure_32 = function isScreen() { /* body not rendered: F5302 */ };
  closure_33 = function isGroup() { /* body not rendered: F5303 */ };
  closure_34 = function getRouteConfigsFromChildren() { /* body not rendered: F5304 */ };
}
