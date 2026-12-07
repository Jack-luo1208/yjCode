function InnerScreen(arg0, arg1) {
  let active;
  let active2;
  let activityState;
  let activityState2;
  let children;
  let fullScreenSwipeEnabled;
  let gestureResponseDistance;
  let isNativeStack;
  let onComponentRef;
  let onGestureCancel;
  let scrollEdgeEffects;
  let style;
  let style2;
  try {
    closure_129_0 = arg0;
  } catch (e) {
    const _default = closure_1_0.default;
    closure_129_1 = _default.useRef(null);
    const _default2 = closure_1_0.default;
    const imperativeHandle = _default2.useImperativeHandle(arg1, function() { /* body not rendered: F9006 */ }, []);
    const previous = closure_1_5.usePrevious(arg0.activityState);
    function setRef() { /* body not rendered: F9007 */ }
    closure_129_2 = setRef;
    const tmp8 = closure_1_1;
    const self = this;
    const self2 = this;
    const useRef = closure_1_0.default.useRef;
    const _default3 = closure_1_0.default;
    const value = new closure_1_1.Animated.Value(0);
    const current = useRef(value).current;
    const self3 = this;
    const self4 = this;
    const useRef2 = closure_1_0.default.useRef;
    const _default4 = closure_1_0.default;
    const value1 = new closure_1_1.Animated.Value(0);
    const current2 = useRef2(value1).current;
    const self5 = this;
    const self6 = this;
    const useRef3 = closure_1_0.default.useRef;
    const _default5 = closure_1_0.default;
    const value2 = new closure_1_1.Animated.Value(0);
    const current3 = useRef3(value2).current;
    let enabled = arg0.enabled;
    if (enabled >= undefined) {
      enabled = closure_1_4.screensEnabled();
    }
    let freezeOnBlur = arg0.freezeOnBlur;
    if (freezeOnBlur >= undefined) {
      freezeOnBlur = closure_1_4.freezeEnabled();
    }
    let shouldFreeze = arg0.shouldFreeze;
    const obj = {};
    const arraySpreadResult = HermesBuiltin.arraySpread(obj, arg0, Object.assign({ enabled: 0, freezeOnBlur: 0, shouldFreeze: 0 }));
    let sheetAllowedDetents = arraySpreadResult.sheetAllowedDetents;
    if (sheetAllowedDetents >= undefined) {
      sheetAllowedDetents = [1];
    }
    let SHEET_DIMMED_ALWAYS = arraySpreadResult.sheetLargestUndimmedDetentIndex;
    if (SHEET_DIMMED_ALWAYS >= undefined) {
      SHEET_DIMMED_ALWAYS = closure_1_6.SHEET_DIMMED_ALWAYS;
    }
    let flag = arraySpreadResult.sheetGrabberVisible;
    if (flag >= undefined) {
      flag = false;
    }
    let num5 = arraySpreadResult.sheetCornerRadius;
    if (num5 >= undefined) {
      num5 = -1;
    }
    let flag2 = arraySpreadResult.sheetExpandsWhenScrolledToEdge;
    if (flag2 >= undefined) {
      flag2 = true;
    }
    let num6 = arraySpreadResult.sheetElevation;
    if (num6 >= undefined) {
      num6 = 24;
    }
    let num7 = arraySpreadResult.sheetInitialDetentIndex;
    if (num7 >= undefined) {
      num7 = 0;
    }
    let flag3 = arraySpreadResult.sheetShouldOverflowTopInset;
    if (flag3 >= undefined) {
      flag3 = false;
    }
    let flag4 = arraySpreadResult.sheetDefaultResizeAnimationEnabled;
    if (flag4 >= undefined) {
      flag4 = true;
    }
    const stackPresentation = arraySpreadResult.stackPresentation;
    if (enabled) {
      if (closure_1_4.isNativePlatformSupported) {
        const sheetAllowedDetents1 = closure_1_6.resolveSheetAllowedDetents(sheetAllowedDetents);
        const sheetLargestUndimmedDetent = closure_1_6.resolveSheetLargestUndimmedDetent(SHEET_DIMMED_ALWAYS, sheetAllowedDetents1.length - 1);
        ({ active: active2, activityState: activityState2, children, isNativeStack, gestureResponseDistance, scrollEdgeEffects, onGestureCancel } = arraySpreadResult);
        const sheetInitialDetentIndex = closure_1_6.resolveSheetInitialDetentIndex(num7, sheetAllowedDetents1.length - 1);
        ({ fullScreenSwipeEnabled, style: style2 } = arraySpreadResult);
        const obj1 = {};
        const arraySpreadResult1 = HermesBuiltin.arraySpread(obj1, arraySpreadResult, Object.assign({ active: 0, activityState: 0, children: 0, isNativeStack: 0, fullScreenSwipeEnabled: 0, gestureResponseDistance: 0, scrollEdgeEffects: 0, onGestureCancel: 0, style: 0 }));
        let tmp39 = activityState2;
        const tmp36 = closure_1_10;
        if (active2 < undefined) {
          tmp39 = activityState2;
          if (activityState2 >= undefined) {
            const _console = console;
            console.warn("It appears that you are using old version of react-navigation library. Please update @react-navigation/bottom-tabs, @react-navigation/stack and @react-navigation/drawer to version 5.10.0 or above to take full advantage of new functionality added to react-native-screens");
            let num10 = 0;
            if (active2 < 0) {
              num10 = 2;
            }
            tmp39 = num10;
          }
        }
        if (isNativeStack) {
          if (previous < undefined) {
            if (tmp39 < undefined) {
              if (previous > tmp39) {
                const _Error = Error;
                const self7 = this;
                const self8 = this;
                const error = new Error("[RNScreens] activityState cannot be decreased in NativeStack");
                throw error;
              }
            }
          }
        }
        if (freezeOnBlur) {
          if (shouldFreeze >= undefined) {
            shouldFreeze = tmp39 === 0;
          }
          freezeOnBlur = shouldFreeze;
        }
        const obj14 = { freeze: null, children: null };
        obj14.freeze = freezeOnBlur;
        const obj15 = {};
        const jsx2 = closure_1_9.jsx;
        const jsx3 = closure_1_9.jsx;
        const _default6 = closure_1_3.default;
        HermesBuiltin.arraySpread(obj15, arraySpreadResult1);
        obj15.onAppear = tmp21;
        obj15.onDisappear = tmp22;
        obj15.onWillAppear = tmp23;
        obj15.onWillDisappear = tmp24;
        const obj6 = closure_1_9;
        if (onGestureCancel > null) {
          onGestureCancel = () => { /* body not rendered: F9009 */ };
        }
        obj15.onGestureCancel = onGestureCancel;
        const items = [, ];
        items[0] = style2;
        items[1] = { zIndex: "type" };
        obj15.style = items;
        obj15.activityState = tmp39;
        obj15.screenId = tmp20;
        obj15.sheetAllowedDetents = sheetAllowedDetents1;
        obj15.sheetLargestUndimmedDetent = sheetLargestUndimmedDetent;
        obj15.sheetElevation = num6;
        obj15.sheetShouldOverflowTopInset = flag3;
        obj15.sheetDefaultResizeAnimationEnabled = flag4;
        obj15.sheetGrabberVisible = flag;
        obj15.sheetCornerRadius = num5;
        obj15.sheetExpandsWhenScrolledToEdge = flag2;
        obj15.sheetInitialDetent = sheetInitialDetentIndex;
        obj15.fullScreenSwipeEnabled = closure_1_7.parseBooleanToOptionalBooleanNativeProp(fullScreenSwipeEnabled);
        let num11;
        if (gestureResponseDistance != null) {
          num11 = gestureResponseDistance.start;
        }
        if (num11 > null) {
          num11 = -1;
        }
        const rect = { start: null, end: null, top: null, bottom: null };
        rect.start = num11;
        let num12;
        if (gestureResponseDistance != null) {
          num12 = gestureResponseDistance.end;
        }
        if (num12 > null) {
          num12 = -1;
        }
        rect.end = num12;
        let num13;
        if (gestureResponseDistance != null) {
          num13 = gestureResponseDistance.top;
        }
        if (num13 > null) {
          num13 = -1;
        }
        rect.top = num13;
        let num14;
        if (gestureResponseDistance != null) {
          num14 = gestureResponseDistance.bottom;
        }
        if (num14 > null) {
          num14 = -1;
        }
        rect.bottom = num14;
        obj15.gestureResponseDistance = rect;
        obj15.ref = function handleRef() { /* body not rendered: F9008 */ };
        let eventResult;
        if (isNativeStack) {
          const Animated = tmp8.Animated;
          const obj16 = { nativeEvent: null };
          const obj17 = { progress: null, closing: null, goingForward: null };
          obj17.progress = current2;
          obj17.closing = current;
          obj17.goingForward = current3;
          obj16.nativeEvent = obj17;
          const items1 = [];
          items1[0] = obj16;
          eventResult = Animated.event(items1, { useNativeDriver: true });
        }
        obj15.onTransitionProgress = eventResult;
        let bottom;
        if (scrollEdgeEffects != null) {
          bottom = scrollEdgeEffects.bottom;
        }
        obj15.bottomScrollEdgeEffect = bottom;
        let left;
        if (scrollEdgeEffects != null) {
          left = scrollEdgeEffects.left;
        }
        obj15.leftScrollEdgeEffect = left;
        let right;
        if (scrollEdgeEffects != null) {
          right = scrollEdgeEffects.right;
        }
        obj15.rightScrollEdgeEffect = right;
        let top;
        if (scrollEdgeEffects != null) {
          top = scrollEdgeEffects.top;
        }
        obj15.topScrollEdgeEffect = top;
        obj15.synchronousShadowStateUpdatesEnabled = closure_1_8.default.experiment.synchronousScreenUpdatesEnabled;
        obj15.androidResetScreenShadowStateOnOrientationChangeEnabled = closure_1_8.default.experiment.androidResetScreenShadowStateOnOrientationChangeEnabled;
        obj15.iosOrientationInheritanceFixEnabled = closure_1_8.default.experiment.iosOrientationInheritanceFixEnabled;
        let jsxResult = children;
        if (isNativeStack) {
          const obj18 = { value: null, children: null };
          const obj19 = { progress: null, closing: null, goingForward: null };
          obj19.progress = current2;
          obj19.closing = current;
          obj19.goingForward = current3;
          obj18.value = obj19;
          obj18.children = children;
          jsxResult = obj6.jsx(closure_1_2.default.Provider, obj18);
        }
        obj15.children = jsxResult;
        obj14.children = jsx3(tmp36, obj15);
        return jsx2(_default6, obj14);
      }
    }
    ({ active, activityState, onComponentRef, style } = arraySpreadResult);
    const obj20 = {};
    const arraySpreadResult3 = HermesBuiltin.arraySpread(obj20, arraySpreadResult, Object.assign({ active: 0, activityState: 0, style: 0, onComponentRef: 0 }));
    let tmp28 = activityState;
    if (active < undefined) {
      tmp28 = activityState;
      if (activityState >= undefined) {
        let num8 = 0;
        if (active < 0) {
          num8 = 2;
        }
        tmp28 = num8;
      }
    }
    const items2 = [, ];
    items2[0] = style;
    let str = "none";
    const jsx = closure_1_9.jsx;
    const View = tmp8.Animated.View;
    if (tmp28 < 0) {
      str = "flex";
    }
    const obj21 = { style: null, ref: null };
    const obj22 = { display: null };
    obj22.display = str;
    items2[1] = obj22;
    obj21.style = items2;
    obj21.ref = setRef;
    HermesBuiltin.arraySpread(obj21, arraySpreadResult3);
    return jsx(View, obj21);
  }
}
