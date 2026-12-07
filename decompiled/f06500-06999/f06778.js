function InitialStateNavigationContainer(arg0) {
  let containerRef;
  let initialState;
  let ref;
  let routeNode;
  ({ initialState, linking: closure_0, containerRef } = arg0);
  closure_1 = containerRef;
  ({ routeNode, ref } = arg0);
  const arraySpreadResult = HermesBuiltin.arraySpread({}, arg0, Object.assign({ initialState: 0, linking: 0, routeNode: 0, containerRef: 0, ref: 0 }));
  let tmp3 = typeof initialState === "object";
  if (typeof initialState === "object") {
    tmp3 = initialState !== null;
  }
  if (tmp3) {
    tmp3 = "then" in initialState;
  }
  if (tmp3) {
    tmp3 = typeof initialState.then === "function";
  }
  let useResult = initialState;
  if (tmp3) {
    const _default = closure_3().default;
    useResult = _default.use(initialState);
  }
  const _default2 = closure_3().default;
  const imperativeHandle = _default2.useImperativeHandle(ref, function() { /* body not rendered: F9518 */ });
  const _default3 = closure_3().default;
  const effect = _default3.useEffect(() => { /* body not rendered: F9519 */ });
  if (useResult >= undefined) {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error("Linking did not produce an initial navigation state. Expo Router always seeds a complete initial state before rendering the navigation container, so this is most likely a bug in expo-router. Please report it at https://github.com/expo/expo/issues.");
    throw error;
  } else {
    const obj = {};
    const jsx = closure_2().jsx;
    const BaseNavigationContainer = closure_6.BaseNavigationContainer;
    HermesBuiltin.arraySpread(obj, arraySpreadResult);
    obj.initialState = useResult;
    obj.UNSTABLE_routeNode = routeNode;
    obj.ref = containerRef;
    return jsx(BaseNavigationContainer, obj);
  }
}
