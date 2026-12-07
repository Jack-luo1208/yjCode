function ScreenStack(arg0) {
  let children;
  let currentScreenId;
  let goBackGesture;
  let nativeContainerStyle;
  let onFinishTransitioning;
  let screenEdgeGesture;
  let screensRefs;
  let transitionAnimation;
  try {
  } catch (e) {
    ({ goBackGesture, screensRefs, currentScreenId, screenEdgeGesture, nativeContainerStyle } = arg0);
    ({ transitionAnimation, onFinishTransitioning, children } = arg0);
    const obj = {};
    const arraySpreadResult = HermesBuiltin.arraySpread(obj, arg0, Object.assign({ goBackGesture: 0, screensRefs: 0, currentScreenId: 0, transitionAnimation: 0, screenEdgeGesture: 0, nativeContainerStyle: 0, onFinishTransitioning: 0, children: 0 }));
    const tmp6 = closure_1_0;
    let current;
    const useRef = closure_1_0.default.useRef;
    const _default = closure_1_0.default;
    if (screensRefs != null) {
      current = screensRefs.current;
    }
    if (current > null) {
      current = {};
    }
    const ref = useRef(current);
    const _default2 = tmp6.default;
    const ref1 = _default2.useRef(null);
    closure_129_0 = ref1;
    const _default3 = tmp6.default;
    const context = _default3.useContext(closure_1_1.GHContext);
    const obj1 = { stackUseEffectCallback: null };
    const _default4 = tmp6.default;
    obj1.stackUseEffectCallback = function stackUseEffectCallback() { /* body not rendered: F9025 */ };
    const ref2 = _default4.useRef(obj1);
    closure_129_1 = ref2;
    const _default5 = tmp6.default;
    const effect = _default5.useEffect(() => { /* body not rendered: F9026 */ });
    const tmp9 = closure_1_1;
    if (typeof closure_1_5 !== "function") {
      const merged = Object.assign();
    }
    let tmp14 = context.name !== "GHWrapper";
    if (tmp14) {
      tmp14 = goBackGesture !== undefined;
    }
    closure_1_2.default(tmp14, "Cannot detect GestureDetectorProvider in a screen that uses `goBackGesture`. Make sure your navigator is wrapped in GestureDetectorProvider.");
    const obj4 = closure_1_2;
    if (typeof closure_1_6 !== "function") {
      const merged1 = Object.assign();
    }
    let tmp17 = goBackGesture !== undefined;
    if (tmp17) {
      tmp17 = ref === null;
    }
    if (tmp17) {
      tmp17 = currentScreenId === undefined;
    }
    obj4.default(tmp17, "Custom Screen Transition require screensRefs and currentScreenId to be provided.");
    const obj8 = { value: null, children: null };
    obj8.value = ref;
    const obj9 = { gestureDetectorBridge: null, goBackGesture: null, transitionAnimation: null, screenEdgeGesture: null, screensRefs: null, currentScreenId: null, children: null };
    obj9.gestureDetectorBridge = ref2;
    obj9.goBackGesture = goBackGesture;
    obj9.transitionAnimation = transitionAnimation;
    const jsx = closure_1_4.jsx;
    const Provider = tmp9.RNSScreensRefContext.Provider;
    const jsx2 = closure_1_4.jsx;
    const tmp19 = closure_1_4;
    if (screenEdgeGesture > null) {
      screenEdgeGesture = false;
    }
    obj9.screenEdgeGesture = screenEdgeGesture;
    obj9.screensRefs = ref;
    obj9.currentScreenId = currentScreenId;
    const obj10 = {};
    const jsx3 = tmp19.jsx;
    const _default6 = closure_1_3.default;
    HermesBuiltin.arraySpread(obj10, arraySpreadResult);
    let backgroundColor;
    if (nativeContainerStyle != null) {
      backgroundColor = nativeContainerStyle.backgroundColor;
    }
    obj10.nativeContainerBackgroundColor = backgroundColor;
    obj10.onFinishTransitioning = onFinishTransitioning;
    obj10.ref = ref1;
    obj10.children = children;
    obj9.children = jsx3(_default6, obj10);
    obj8.children = jsx2(context, obj9);
    return jsx(Provider, obj8);
  }
}
