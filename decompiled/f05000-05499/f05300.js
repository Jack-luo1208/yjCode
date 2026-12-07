function useNavigationBuilder(arg0, arg1) {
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
    const lazyValue = closure_27.useLazyValue(function() { /* body not rendered: F8809 */ });
    closure_8 = lazyValue;
    const reduced1 = reduced.reduce(function() { /* body not rendered: F8810 */ }, {});
    closure_9 = reduced1;
    const mapped = reduced.map(() => { /* body not rendered: F8811 */ });
    closure_10 = mapped;
    closure_11 = mapped.reduce(() => { /* body not rendered: F8812 */ }, {});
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
              const defaultResult = closure_9.default(() => { /* body not rendered: F8814 */ });
              closure_17 = defaultResult;
              const eventEmitter = closure_23.useEventEmitter(() => { /* body not rendered: F8815 */ });
              closure_18 = eventEmitter;
              const obj13 = { state: null, emitter: null };
              obj13.state = memo;
              obj13.emitter = eventEmitter;
              const focusEvents = closure_24.useFocusEvents(obj13);
              const childListeners = closure_19.useChildListeners();
              ({ listeners, addListener } = childListeners);
              const defaultResult1 = closure_9.default(function() { /* body not rendered: F8816 */ });
              const items1 = [, , ];
              items1[0] = defaultResult;
              items1[1] = routeNode;
              items1[2] = lazyValue;
              const obj5 = closure_3();
              const registerRouter = closure_6.useRegisterRouter(resetNavigatorStateResult.key, obj5.useMemo(() => { /* body not rendered: F8817 */ }, items1));
              const clientLayoutEffect = closure_20.useClientLayoutEffect(() => { /* body not rendered: F8818 */ });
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
              const effect = obj8.useEffect(() => { /* body not rendered: F8820 */ }, items2);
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
}
