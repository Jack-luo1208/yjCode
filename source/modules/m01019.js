module.exports = function f1021(global, require, importDefault, importAll, module, exports, dependencyMap) {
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
        const obj = closure_31(undefined);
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
  closure_32 = function BaseNavigationContainer() {
  var arg0;

  let addListener;
  let children;
  let consumeReportEvents;
  let initialState;
  let isWaitingForLayouts;
  let processIntent;
  let ref;
  let report;
  let theme;
  let tmp13;
  let tmp23;
  let tmp55;
  let tmp56;
  const UNSTABLE_routeNode = arg0.UNSTABLE_routeNode;
  closure_0 = UNSTABLE_routeNode;
  ({ ref, initialState, theme, children } = arg0);
  const useResult = closure_3().use(closure_23.NavigationStateContext);
  const useResult1 = closure_3().use(closure_10.RouteInfoContext);
  closure_1 = useResult1;
  const useResult2 = closure_3().use(closure_11.RouterConfigContext);
  const tmp6 = closure_13;
  const useResult3 = closure_3().use(closure_13.RoutingQueueApiContext);
  const useResult4 = closure_3().use(closure_13.NavigationPendingContext);
  const useResult5 = closure_3().use(closure_9.GlobalRoutesWithRemovalPreventedContext);
  const tmp = closure_23;
  const tmp3 = closure_10;
  if (useResult.isDefault) {
    if (useResult3 < undefined) {
      if (useResult5 < undefined) {
        const eventEmitter = closure_29.useEventEmitter();
        closure_2 = eventEmitter;
        const obj25 = closure_3();
        const state1 = obj25.useState(function() { /* body not rendered: F9524 */ });
        [tmp13, ] = state1;
        const obj = { initialState: null, routeNode: null, registry: null, routesWithRemovalPrevented: null, linking: null, redirects: null };
        obj.initialState = initialState;
        obj.routeNode = UNSTABLE_routeNode;
        obj.registry = tmp13;
        obj.routesWithRemovalPrevented = useResult5;
        let linking;
        const useNavigationTreeReducer = closure_14.useNavigationTreeReducer;
        if (useResult2 != null) {
          linking = useResult2.linking;
        }
        obj.linking = linking;
        let redirects;
        if (useResult2 != null) {
          redirects = useResult2.redirects;
        }
        obj.redirects = redirects;
        const navigationTreeReducer = useNavigationTreeReducer(obj);
        const state = navigationTreeReducer.state;
        closure_4 = state;
        const resetNavigator = navigationTreeReducer.resetNavigator;
        closure_5 = resetNavigator;
        const handleAction = navigationTreeReducer.handleAction;
        closure_6 = handleAction;
        ({ isWaitingForLayouts, report, consumeReportEvents, processIntent } = navigationTreeReducer);
        const obj2 = closure_3();
        const state2 = obj2.useState(closure_7.createBrowserHistoryAdapter);
        [tmp23] = state2;
        const navigationTreeReportEvents = closure_15.useNavigationTreeReportEvents(report, consumeReportEvents, tmp23);
        const obj3 = closure_3();
        const memo = obj3.useMemo(function() {

  return { register() {
  var arg0, arg1;

  closure_129_0 = arg0;
  closure_129_1 = arg1;
  closure_3(function() {
  var arg0;

  const tmp = closure_0;
  if (arg0.get(closure_0) >= closure_1) {
    return arg0;
  } else {
    const _Map = Map;
    const self = this;
    const self2 = this;
    const map = new Map(arg0);
    return map.set(tmp, tmp2);
  }

});

}, unregister() {
  var arg0, arg1;

  closure_129_0 = arg0;
  closure_129_1 = arg1;
  closure_3(function() {
  var arg0;

  const tmp = closure_0;
  if (arg0.get(closure_0) < closure_1) {
    return arg0;
  } else {
    const _Map = Map;
    const self = this;
    const self2 = this;
    const map = new Map(arg0);
    map.delete(tmp);
    return map;
  }

});

} };

}, []);
        const childListeners = closure_27.useChildListeners();
        ({ listeners: closure_7, addListener } = childListeners);
        closure_8 = addListener;
        const defaultResult = closure_16.default(() => { /* body not rendered: F9526 */ });
        closure_9 = defaultResult;
        const defaultResult1 = closure_16.default(() => {
  var arg0;

  closure_6(arg0);

});
        closure_10 = defaultResult1;
        const defaultResult2 = closure_16.default(() => {

  if (closure_7.focus[0] > null) {
    return false;
  } else {
    const focus = tmp.focus;
    const tmp2 = focus[0](() => { /* body not rendered: F10810 */ });
    if (tmp2.handled) {
      return tmp2.result;
    } else {
      return false;
    }
  }

});
        closure_11 = defaultResult2;
        const defaultResult3 = closure_16.default(() => {

  return closure_4;

});
        closure_12 = defaultResult3;
        const focusedCanGoBack = closure_19.getFocusedCanGoBack(state);
        const canDismiss = closure_18.getCanDismiss(state);
        const defaultResult4 = closure_16.default(function() { /* body not rendered: F9530 */ });
        closure_13 = defaultResult4;
        const optionsGetters = closure_30.useOptionsGetters({});
        const addOptionsGetter = optionsGetters.addOptionsGetter;
        closure_14 = addOptionsGetter;
        const getCurrentOptions = optionsGetters.getCurrentOptions;
        closure_15 = getCurrentOptions;
        const items = [, , , , , , ];
        items[0] = defaultResult2;
        items[1] = defaultResult;
        items[2] = defaultResult1;
        items[3] = eventEmitter;
        items[4] = getCurrentOptions;
        items[5] = defaultResult4;
        items[6] = defaultResult3;
        const obj4 = closure_3();
        const memo1 = obj4.useMemo(() => { /* body not rendered: F9531 */ }, items);
        closure_16 = memo1;
        const items1 = [];
        items1[0] = memo1;
        const obj5 = closure_3();
        const imperativeHandle = obj5.useImperativeHandle(ref, function() {

  return closure_16;

}, items1);
        const items2 = [, , ];
        items2[0] = addListener;
        items2[1] = handleAction;
        items2[2] = resetNavigator;
        const obj6 = closure_3();
        const memo2 = obj6.useMemo(function() {

  return { addListener: closure_8, handleAction: closure_6, resetNavigator: closure_5 };

}, items2);
        const items3 = [, ];
        items3[0] = state;
        items3[1] = addOptionsGetter;
        const obj7 = closure_3();
        const memo3 = obj7.useMemo(function() {

  return { state: closure_4, addOptionsGetter: closure_14 };

}, items3);
        const items4 = [, , ];
        items4[0] = state;
        items4[1] = UNSTABLE_routeNode;
        items4[2] = useResult1;
        const obj8 = closure_3();
        const memo4 = obj8.useMemo(() => { /* body not rendered: F9535 */ }, items4);
        const obj9 = closure_3();
        const state3 = obj9.useState(memo4);
        [tmp55, tmp56] = state3;
        const tmp35 = closure_19;
        const tmp37 = closure_18;
        if (!closure_8.areUrlObjectsEqual(tmp55, memo4)) {
          tmp56(memo4);
        }
        const items5 = [, ];
        items5[0] = defaultResult3;
        items5[1] = state;
        const obj10 = closure_3();
        const effect = obj10.useEffect(function() {

  closure_12();

}, items5);
        const items6 = [, ];
        items6[0] = eventEmitter;
        items6[1] = state;
        const clientLayoutEffect = closure_28.useClientLayoutEffect(() => {

  const obj = { type: "state", data: null };
  const obj1 = { state: closure_4 };
  obj.data = obj1;
  closure_2.emit(obj);

}, items6);
        const obj1 = { value: null, children: null };
        obj1.value = memo1;
        const jsx = closure_2().jsx;
        const Provider = closure_22.NavigationContainerRefContext.Provider;
        const obj26 = { value: null, children: null };
        obj26.value = memo2;
        const jsx2 = closure_2().jsx;
        const Provider2 = closure_21.NavigationBuilderContext.Provider;
        const obj27 = { value: null, children: null };
        obj27.value = memo3;
        const jsx3 = closure_2().jsx;
        const Provider3 = tmp.NavigationStateContext.Provider;
        const obj28 = { value: null, children: null };
        obj28.value = tmp55;
        const jsx4 = closure_2().jsx;
        const Provider4 = tmp3.RouteInfoContext.Provider;
        const obj29 = { value: null, children: null };
        obj29.value = state;
        const jsxs = closure_2().jsxs;
        const Provider5 = closure_24.RootNavigationStateContext.Provider;
        const obj30 = { value: null, children: null };
        obj30.value = focusedCanGoBack;
        const jsx5 = closure_2().jsx;
        const CanGoBackContext = tmp35.CanGoBackContext;
        const obj31 = { value: null, children: null };
        obj31.value = canDismiss;
        const jsx6 = closure_2().jsx;
        const CanDismissContext = tmp37.CanDismissContext;
        const obj32 = { value: null, children: null };
        obj32.value = memo;
        const jsx7 = closure_2().jsx;
        const Provider6 = closure_12.RouterRegistrySettersContext.Provider;
        const jsx8 = closure_2().jsx;
        const EnsureSingleNavigator = closure_20.EnsureSingleNavigator;
        let tmp78 = useResult4;
        const jsx9 = closure_2().jsx;
        const NavigationPendingContext = tmp6.NavigationPendingContext;
        if (!useResult4) {
          tmp78 = isWaitingForLayouts;
        }
        const obj33 = { children: null };
        const obj34 = { value: null, children: null };
        obj34.value = tmp78;
        const obj35 = { value: null, children: null };
        obj35.value = theme;
        obj35.children = children;
        obj34.children = closure_2().jsx(closure_26.ThemeProvider, obj35);
        obj33.children = jsx9(NavigationPendingContext, obj34);
        obj32.children = jsx8(EnsureSingleNavigator, obj33);
        obj31.children = jsx7(Provider6, obj32);
        obj30.children = jsx6(CanDismissContext, obj31);
        const items7 = [, , , ];
        items7[0] = jsx5(CanGoBackContext, obj30);
        const obj36 = { enqueue: null, setTransitionMode: null };
        ({ enqueue: obj22.enqueue, setTransitionMode: obj22.setTransitionMode } = useResult3);
        items7[1] = closure_2().jsx(tmp6.ImperativeRoutingQueueBridge, obj36);
        const obj37 = { processIntent: null };
        obj37.processIntent = processIntent;
        items7[2] = closure_2().jsx(closure_6.RoutingQueueDrainer, obj37);
        const obj38 = { adapter: null };
        obj38.adapter = tmp23;
        items7[3] = closure_2().jsx(closure_5.BrowserHistorySync, obj38);
        obj29.children = items7;
        obj28.children = jsxs(Provider5, obj29);
        obj27.children = jsx4(Provider4, obj28);
        obj26.children = jsx3(Provider3, obj27);
        obj1.children = jsx2(Provider2, obj26);
        return jsx(Provider, obj1);
      }
    }
    const _Error2 = Error;
    const self3 = this;
    const self4 = this;
    const error = new Error("The navigation container requires the shared routing state provided by `ExpoRoot`. Render the navigation container inside `ExpoRoot`.");
    throw error;
  } else {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error1 = new Error("Looks like you have nested a 'NavigationContainer' inside another. Normally you need only one container at the root of the app, so this was probably an error. If you need to render an isolated navigation tree inside a screen, install '@react-navigation/native' and use its NavigationContainer instead.");
    throw error1;
  }

};
  const obj = { enumerable: true, get() {

  return closure_32;

} };
  Object.defineProperty(exports, "BaseNavigationContainer", obj);
  closure_4 = require(660);
  closure_5 = require(1020);
  closure_6 = require(1021);
  closure_7 = require(1022);
  closure_8 = require(896);
  closure_9 = require(630);
  closure_10 = require(998);
  closure_11 = require(1018);
  closure_12 = require(688);
  closure_13 = require(689);
  closure_14 = require(1023);
  closure_15 = require(1055);
  const _module = require(715);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  closure_16 = tmp4;
  closure_17 = require(639);
  closure_18 = require(707);
  closure_19 = require(930);
  closure_20 = require(724);
  closure_21 = require(716);
  closure_22 = require(673);
  closure_23 = require(717);
  closure_24 = require(718);
  const _module1 = require(1056);
  const _module2 = require(1057);
  closure_25 = require(638);
  closure_26 = require(681);
  closure_27 = require(719);
  closure_28 = require(632);
  closure_29 = require(729);
  closure_30 = require(727);
}
