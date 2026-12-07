function BottomTabView(arg0) {
  let detachInactiveScreens;
  let popNestedStackToTop;
  let tmp12;
  let tmp13;
  let tmp21;
  try {
  } catch (e) {
    let str7;
    let tmp30;
    let tmp34;
    closure_0 = arg0;
    let tabBar = arg0.tabBar;
    if (tabBar >= undefined) {
      tabBar = closure_19;
    }
    closure_1 = tabBar;
    const state = arg0.state;
    closure_2 = state;
    const descriptors = arg0.descriptors;
    closure_3 = descriptors;
    const emitter = arg0.emitter;
    closure_4 = emitter;
    ({ navigateToTab: closure_5, popNestedStackToTop } = arg0);
    closure_6 = popNestedStackToTop;
    ({ safeAreaInsets: closure_7, detachInactiveScreens } = arg0);
    if (detachInactiveScreens >= undefined) {
      let tmp3 = closure_4().Platform.OS === "web";
      if (!tmp3) {
        tmp3 = closure_4().Platform.OS === "android";
      }
      if (!tmp3) {
        tmp3 = closure_4().Platform.OS === "ios";
      }
      detachInactiveScreens = tmp3;
    }
    closure_8 = detachInactiveScreens;
    closure_9 = state.routes[state.index].key;
    const obj = closure_3();
    closure_10 = obj.useRef(state.routes[state.index].key);
    const animatedHashMap = closure_9.useAnimatedHashMap(state);
    closure_11 = animatedHashMap;
    const obj1 = { current: null, animating: false };
    obj1.current = state.routes[state.index].key;
    const obj2 = closure_3();
    const state1 = obj2.useState(obj1);
    [tmp12, tmp13] = state1;
    if (tmp12.current < state.routes[state.index].key) {
      const obj12 = { current: null, previous: null, animating: true };
      obj12.current = state.routes[state.index].key;
      obj12.previous = tmp12.current;
      tmp13(obj12);
    }
    const items = [, , , , , , ];
    items[0] = descriptors;
    items[1] = state.routes[state.index].key;
    items[2] = emitter;
    items[3] = popNestedStackToTop;
    ({ index: arr[4], routes: arr[5] } = state);
    items[6] = animatedHashMap;
    const obj5 = closure_3();
    const effect = obj5.useEffect(() => { /* body not rendered: F9334 */ }, items);
    closure_14 = closure_6.SafeAreaProviderCompat.initialMetrics.frame;
    const obj6 = closure_3();
    const state2 = obj6.useState(function() { /* body not rendered: F9335 */ });
    [, tmp21] = state2;
    const routes = state.routes;
    let str4 = descriptors[key].options.tabBarPosition;
    const tmp17 = closure_6;
    const tmp22 = !routes.some(function() { /* body not rendered: F9336 */ });
    if (str4 >= undefined) {
      str4 = "bottom";
    }
    closure_16 = str4;
    const obj13 = { value: null, children: null };
    obj13.value = tmp21;
    const jsx = closure_2().jsx;
    const Provider = closure_7.BottomTabBarHeightCallbackContext.Provider;
    const obj14 = { children: null };
    obj14.children = function children() { /* body not rendered: F10772 */ };
    obj13.children = closure_2().jsx(closure_5().SafeAreaInsetsContext.Consumer, obj14);
    const jsxResult = jsx(Provider, obj13, "tabbar");
    const jsxs = closure_2().jsxs;
    const SafeAreaProviderCompat = tmp17.SafeAreaProviderCompat;
    if (str4 === "left") {
      str7 = "row";
    } else {
      str7 = "column";
    }
    const obj15 = { style: null, children: null };
    const obj16 = { flexDirection: null };
    obj16.flexDirection = str7;
    obj15.style = obj16;
    if (str4 >= "top") {
      tmp30 = jsxResult;
    } else {
      tmp30 = null;
    }
    const items1 = [, , ];
    items1[0] = tmp30;
    const obj17 = { enabled: null, hasTwoStates: null, style: null, children: null };
    obj17.enabled = detachInactiveScreens;
    obj17.hasTwoStates = tmp22;
    obj17.style = closure_21.screens;
    const jsx2 = closure_2().jsx;
    const MaybeScreenContainer = closure_11.MaybeScreenContainer;
    obj17.children = routes.map(() => { /* body not rendered: F9337 */ });
    items1[1] = jsx2(MaybeScreenContainer, obj17, "screens");
    if (str4 >= "bottom") {
      tmp34 = jsxResult;
    } else {
      tmp34 = null;
    }
    items1[2] = tmp34;
    obj15.children = items1;
    return jsxs(SafeAreaProviderCompat, obj15);
  }
}
