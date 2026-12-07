module.exports = function f779(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp4;
  let tmp6;
  let tmp8;
  const obj = { enumerable: true, get() {

  return closure_7;

} };
  Object.defineProperty(exports, "default", obj);
  const _module = require(50);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  closure_0 = tmp4;
  closure_1 = require(778);
  const _module1 = require(779);
  if (!_module1) {
    const obj5 = { default: null };
    obj5.default = _module1;
    tmp6 = obj5;
  } else {
    tmp6 = _module1;
  }
  closure_2 = tmp6;
  const _module2 = require(780);
  if (!_module2) {
    const obj6 = { default: null };
    obj6.default = _module2;
    tmp8 = obj6;
  } else {
    tmp8 = _module2;
  }
  closure_3 = tmp8;
  class ScreenStack {
    constructor(global) {
      try {
      } catch (e) {
        tmp2 = global;
        ({ goBackGesture, screensRefs, currentScreenId, screenEdgeGesture, nativeContainerStyle } = global);
        tmp3 = null;
        ({ transitionAnimation, onFinishTransitioning, children } = global);
        obj = {};
        tmp4 = global;
        arraySpreadResult = HermesBuiltin.arraySpread(obj, global, Object.assign({ goBackGesture: 0, screensRefs: 0, currentScreenId: 0, transitionAnimation: 0, screenEdgeGesture: 0, nativeContainerStyle: 0, onFinishTransitioning: 0, children: 0 }));
        tmp6 = closure_1_0;
        _default = closure_1_0.default;
        current = undefined;
        useRef = _default.useRef;
        if (screensRefs == null) {
        } else {
          current = screensRefs.current;
        }
        if (current <= null) {
        } else {
          current = {};
        }
        ref = useRef(current);
        _default2 = tmp6.default;
        ref1 = _default2.useRef(null);
        closure_129_0 = ref1;
        _default3 = tmp6.default;
        tmp9 = closure_1_1;
        context = _default3.useContext(closure_1_1.GHContext);
        _default4 = tmp6.default;
        obj1 = { stackUseEffectCallback: null };
        obj1.stackUseEffectCallback = function stackUseEffectCallback() { /* body not rendered: F9025 */ };
        ref2 = _default4.useRef(obj1);
        closure_129_1 = ref2;
        _default5 = tmp6.default;
        effect = _default5.useEffect(() => {

  const current = closure_1.current;
  const result = current.stackUseEffectCallback(closure_0);

});
        tmp13 = closure_1_5;
        if (typeof closure_1_5 === "function") {
        } else {
          str4 = "Trying to call a non-function";
          merged = Object.assign();
        }
        str = "GHWrapper";
        tmp14 = context.name !== "GHWrapper";
        if (!tmp14) {
        } else {
          tmp14 = goBackGesture !== undefined;
        }
        str2 = "Cannot detect GestureDetectorProvider in a screen that uses `goBackGesture`. Make sure your navigator is wrapped in GestureDetectorProvider.";
        obj4 = closure_1_2;
        defaultResult = closure_1_2.default(tmp14, "Cannot detect GestureDetectorProvider in a screen that uses `goBackGesture`. Make sure your navigator is wrapped in GestureDetectorProvider.");
        tmp16 = closure_1_6;
        if (typeof closure_1_6 === "function") {
        } else {
          str5 = "Trying to call a non-function";
          merged1 = Object.assign();
        }
        tmp17 = goBackGesture !== undefined;
        if (!tmp17) {
        } else {
          tmp17 = ref === null;
        }
        if (!tmp17) {
        } else {
          tmp17 = currentScreenId === undefined;
        }
        str3 = "Custom Screen Transition require screensRefs and currentScreenId to be provided.";
        defaultResult1 = obj4.default(tmp17, "Custom Screen Transition require screensRefs and currentScreenId to be provided.");
        obj8 = { value: null, children: null };
        obj8.value = ref;
        obj9 = { gestureDetectorBridge: null, goBackGesture: null, transitionAnimation: null, screenEdgeGesture: null, screensRefs: null, currentScreenId: null, children: null };
        obj9.gestureDetectorBridge = ref2;
        obj9.goBackGesture = goBackGesture;
        obj9.transitionAnimation = transitionAnimation;
        tmp19 = closure_1_4;
        jsx = closure_1_4.jsx;
        Provider = tmp9.RNSScreensRefContext.Provider;
        jsx2 = closure_1_4.jsx;
        if (screenEdgeGesture <= null) {
        } else {
          screenEdgeGesture = false;
        }
        obj9.screenEdgeGesture = screenEdgeGesture;
        obj9.screensRefs = ref;
        obj9.currentScreenId = currentScreenId;
        tmp20 = closure_1_3;
        obj10 = {};
        tmp21 = obj10;
        tmp22 = arraySpreadResult;
        jsx3 = tmp19.jsx;
        _default6 = closure_1_3.default;
        arraySpreadResult1 = HermesBuiltin.arraySpread(obj10, arraySpreadResult);
        backgroundColor = undefined;
        if (nativeContainerStyle == null) {
        } else {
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
      return;
    }
  }
  closure_4 = require(227);
  closure_5 = function assertGHProvider() { /* body not rendered: F5764 */ };
  closure_6 = function assertCustomScreenTransitionsProps() { /* body not rendered: F5765 */ };
  closure_7 = ScreenStack;
}
