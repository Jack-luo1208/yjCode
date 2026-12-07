module.exports = function f755(global, require, importDefault, importAll, module, exports, dependencyMap) {
  try {
    closure_0 = require;
    closure_1 = dependencyMap;
  } catch (e) {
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
      const obj = closure_19(undefined);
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
    closure_4 = function _reactnative() {

  const tmp = closure_0(closure_1[2]);
  closure_129_0 = tmp;
  closure_4 = function _reactnative() {

  return closure_0;

};
  return tmp;

};
    closure_5 = function _reactnativesafeareacontext() {

  const tmp = closure_0(closure_1[3]);
  closure_129_0 = tmp;
  closure_5 = function _reactnativesafeareacontext() {

  return closure_0;

};
  return tmp;

};
    closure_6 = function _reactnativescreens() {

  const tmp = closure_0(closure_1[4]);
  closure_129_0 = tmp;
  closure_6 = function _reactnativescreens() {

  return closure_0;

};
  return tmp;

};
    closure_19 = function _getRequireWildcardCache() {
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
    closure_19 = function _getRequireWildcardCache() {
  var arg0;

  return arg0 ? closure_1 : closure_0;

};
    if (arg0) {
      tmp = weakMap1;
    }
    return tmp;
  }

};
    closure_23 = function NativeStackView() {
  var arg0;

  let isPreloaded;
  const state = arg0.state;
  closure_0 = state;
  const descriptors = arg0.descriptors;
  closure_1 = descriptors;
  ({ emit: closure_2, pop: closure_3, isPreloaded } = arg0);
  closure_4 = isPreloaded;
  const isRemovalPrevented = arg0.isRemovalPrevented;
  closure_5 = isRemovalPrevented;
  const unstable_nativeProps = arg0.unstable_nativeProps;
  closure_6 = undefined;
  closure_7 = undefined;
  closure_8 = undefined;
  closure_9 = undefined;
  const colors = closure_10.useTheme().colors;
  closure_6 = closure_15.useDismissedRouteError(state, isPreloaded).setNextDismissedKey;
  const useResult = closure_3().use(closure_11.ScreenPresentationContext);
  let tmp3 = useResult === "formSheet";
  if (!tmp3) {
    tmp3 = useResult === "transparentModal";
  }
  if (!tmp3) {
    tmp3 = useResult === "containedTransparentModal";
  }
  const invalidPreventRemoveError = closure_16.useInvalidPreventRemoveError(descriptors, isRemovalPrevented);
  const routes = state.routes;
  const found = routes.filter(() => {
  var arg0;

  return !closure_4(arg0.key);

});
  closure_7 = found;
  closure_8 = closure_13.getModalRouteKeys(found, descriptors);
  closure_9 = found.findIndex(() => {
  var arg0, arg1;

  let hasItem = arg1 > 0;
  if (hasItem) {
    hasItem = closure_8.includes(arg0.key);
  }
  return hasItem;

});
  const jsx = closure_2().jsx;
  const SafeAreaProviderCompat = closure_9.SafeAreaProviderCompat;
  const jsx2 = closure_2().jsx;
  let tmp5;
  const ScreenStack = closure_6().ScreenStack;
  if (!tmp3) {
    const obj1 = { backgroundColor: null };
    obj1.backgroundColor = colors.background;
    tmp5 = obj1;
  }
  const obj5 = { children: null };
  const obj6 = { nativeContainerStyle: tmp5, style: closure_24.container };
  HermesBuiltin.arraySpread(obj6, unstable_nativeProps);
  const routes1 = state.routes;
  obj6.children = routes1.map(function() { /* body not rendered: F8998 */ });
  obj5.children = jsx2(ScreenStack, obj6);
  return jsx(SafeAreaProviderCompat, obj5);

};
    const _Object = Object;
    const _Object2 = Object;
    const obj = { enumerable: true, get: null };
    obj.get = function get() {

  return closure_23;

};
    Object.defineProperty(exports, "NativeStackView", obj);
    closure_7 = require(612);
    closure_8 = require(806);
    closure_9 = require(807);
    closure_10 = require(633);
    closure_11 = require(858);
    closure_12 = require(859);
    closure_13 = require(860);
    closure_14 = require(861);
    closure_15 = require(862);
    closure_16 = require(863);
    closure_17 = require(864);
    closure_18 = require(865);
    closure_20 = 56;
    closure_21 = closure_4().Platform.OS !== "web";
    closure_22 = function SceneView() {
  var arg0;

  let animation;
  let animationDuration;
  let animationMatchesGesture;
  let animationTypeForReplace;
  let autoHideHomeIndicator;
  let contentStyle;
  let descriptor;
  let focused;
  let fullScreenGestureEnabled;
  let gestureDirection;
  let gestureEnabled;
  let gestureResponseDistance;
  let hasModalBelow;
  let header;
  let headerBackButtonMenuEnabled;
  let headerBackground;
  let headerShown;
  let headerTransparent;
  let index;
  let isPreloaded;
  let isRemovalPrevented;
  let keyboardHandlingEnabled;
  let name;
  let navigation;
  let navigationBarColor;
  let navigationBarHidden;
  let navigationBarTranslucent;
  let nextDescriptor;
  let onAppear;
  let onDisappear;
  let onDismissed;
  let onGestureCancel;
  let onHeaderBackButtonClicked;
  let onNativeDismissCancelled;
  let onSheetDetentChanged;
  let onWillAppear;
  let onWillDisappear;
  let options;
  let orientation;
  let presentation;
  let previousDescriptor;
  let route;
  let scrollEdgeEffects;
  let sheetAllowedDetents;
  let statusBarAnimation;
  let statusBarBackgroundColor;
  let statusBarHidden;
  let statusBarStyle;
  let statusBarTranslucent;
  let title;
  let tmp26;
  let tmp27;
  let unstable_nativeProps;
  let unstable_sheetFooter;
  ({ route, descriptor, previousDescriptor, nextDescriptor, hasModalBelow, isRemovalPrevented } = arg0);
  closure_0 = undefined;
  closure_1 = undefined;
  closure_2 = undefined;
  closure_3 = undefined;
  closure_4 = undefined;
  closure_5 = undefined;
  closure_6 = undefined;
  closure_7 = undefined;
  closure_8 = undefined;
  closure_9 = undefined;
  ({ navigation, options } = descriptor);
  closure_0 = options;
  ({ animation, animationMatchesGesture, presentation } = options);
  ({ index, focused, isPreloaded, onWillDisappear, onWillAppear, onAppear, onDisappear, onDismissed, onHeaderBackButtonClicked, onNativeDismissCancelled, onGestureCancel, onSheetDetentChanged } = arg0);
  const render = descriptor.render;
  if (presentation >= undefined) {
    let str = "card";
    if (tmp) {
      str = "modal";
    }
    presentation = str;
  }
  ({ fullScreenGestureEnabled, animationTypeForReplace, animationDuration } = options);
  if (animationTypeForReplace >= undefined) {
    animationTypeForReplace = "push";
  }
  let flag = options.fullScreenGestureShadowEnabled;
  if (flag >= undefined) {
    flag = true;
  }
  ({ gestureDirection, gestureEnabled } = options);
  if (gestureDirection >= undefined) {
    let str2 = "vertical";
    if (presentation >= "card") {
      str2 = "horizontal";
    }
    gestureDirection = str2;
  }
  ({ header, headerShown, headerBackground, headerTransparent, sheetAllowedDetents, gestureResponseDistance, headerBackButtonMenuEnabled, autoHideHomeIndicator, keyboardHandlingEnabled, navigationBarColor, navigationBarTranslucent, navigationBarHidden, orientation } = options);
  if (sheetAllowedDetents >= undefined) {
    sheetAllowedDetents = [1];
  }
  let num = options.sheetLargestUndimmedDetentIndex;
  if (num >= undefined) {
    num = -1;
  }
  let flag2 = options.sheetGrabberVisible;
  if (flag2 >= undefined) {
    flag2 = false;
  }
  let num2 = options.sheetCornerRadius;
  if (num2 >= undefined) {
    num2 = -1;
  }
  let num3 = options.sheetElevation;
  if (num3 >= undefined) {
    num3 = 24;
  }
  let flag3 = options.sheetExpandsWhenScrolledToEdge;
  if (flag3 >= undefined) {
    flag3 = true;
  }
  let num4 = options.sheetInitialDetentIndex;
  if (num4 >= undefined) {
    num4 = 0;
  }
  let flag4 = options.sheetShouldOverflowTopInset;
  if (flag4 >= undefined) {
    flag4 = false;
  }
  let flag5 = options.sheetResizeAnimationEnabled;
  if (flag5 >= undefined) {
    flag5 = true;
  }
  ({ statusBarTranslucent, scrollEdgeEffects, unstable_nativeProps } = options);
  ({ statusBarAnimation, statusBarHidden, statusBarStyle, statusBarBackgroundColor, unstable_sheetFooter, contentStyle } = options);
  const routeNode = closure_7.useRouteNode();
  const tmp3 = closure_8;
  const useWarnOnce = closure_8.useWarnOnce;
  const combined = "Route \"" + route.name + "\" uses presentation \"" + options.presentation + "\" but is the first screen in its native stack, so it is rendered as a card. Add unstable_settings.anchor to the stack layout to place a non-modal screen before this route.";
  if (routeNode) {
    const _HermesInternal = HermesInternal;
    name = "" + routeNode.contextKey + ":" + route.name;
  } else {
    name = route.name;
  }
  const warnOnce = useWarnOnce(combined, false, name);
  const useWarnOnce2 = tmp3.useWarnOnce;
  const combined1 = "Route \"" + route.name + "\" has no presentation option, so it is shown as a modal because a modal screen is below it. This may change in a future version. Set presentation from route params with options={({ route }) => ...}, or use separate card and formSheet screens that render the same component.";
  const warnOnce2 = useWarnOnce2(combined1, false, "" + route.key + ":above-modal");
  const useWarnOnce3 = tmp3.useWarnOnce;
  const combined2 = "Route \"" + route.name + "\" uses presentation \"card\" above a modal screen, so it is pushed behind the modal and is not visible until the modal closes. Use a modal presentation for this route, or close the modal before you navigate.";
  const warnOnce3 = useWarnOnce3(combined2, false, "" + route.key + ":card-above-modal");
  let tmp10 = fullScreenGestureEnabled;
  let tmp11 = animationMatchesGesture;
  let str6 = animation;
  if (gestureDirection >= "vertical") {
    tmp10 = fullScreenGestureEnabled;
    tmp11 = animationMatchesGesture;
    str6 = animation;
    if (closure_4().Platform.OS >= "ios") {
      let flag6 = fullScreenGestureEnabled;
      if (fullScreenGestureEnabled >= undefined) {
        flag6 = true;
      }
      let flag7 = animationMatchesGesture;
      if (animationMatchesGesture >= undefined) {
        flag7 = true;
      }
      tmp10 = flag6;
      tmp11 = flag7;
      str6 = animation;
      if (animation >= undefined) {
        str6 = "slide_from_bottom";
        tmp10 = flag6;
        tmp11 = flag7;
      }
    }
  }
  let gestureDirection1;
  if (nextDescriptor != null) {
    gestureDirection1 = nextDescriptor.options.gestureDirection;
  }
  if (gestureDirection1 <= null) {
    gestureDirection = gestureDirection1;
  }
  if (index >= 0) {
    presentation = "card";
  }
  const colors = closure_10.useTheme().colors;
  const safeAreaInsets = closure_5().useSafeAreaInsets();
  closure_1 = safeAreaInsets;
  let tmp16 = presentation === "modal";
  const tmp14 = closure_10;
  if (!tmp16) {
    tmp16 = presentation === "formSheet";
  }
  if (!tmp16) {
    tmp16 = presentation === "pageSheet";
  }
  closure_2 = tmp16;
  let tmp17 = closure_4().Platform.OS === "ios";
  if (tmp17) {
    let isTV = closure_4().Platform.isPad;
    if (!isTV) {
      isTV = closure_4().Platform.isTV;
    }
    tmp17 = !isTV;
  }
  const obj = closure_9;
  const useResult = closure_3().use(closure_9.HeaderShownContext);
  let num5 = closure_3().use(closure_9.HeaderHeightContext);
  const useResult1 = closure_3().use(closure_9.HeaderBackContext);
  let num6 = 0;
  if (!useResult) {
    if (closure_4().Platform.OS < "ios") {
      if (!tmp17) {
        num6 = safeAreaInsets.top;
      } else {
        num6 = 0;
      }
    } else {
      num6 = 0;
    }
  }
  closure_3 = num6;
  const frameSize = obj.useFrameSize(function() { /* body not rendered: F9000 */ });
  const obj2 = closure_3();
  const state = obj2.useState(frameSize);
  [tmp26, tmp27] = state;
  const obj3 = closure_3();
  closure_5 = obj3.useCallback(closure_12.debounce(tmp27, 100), []);
  let tmp29 = "usesNewAndroidHeaderHeightImplementation" in closure_6().compatibilityFlags;
  if (tmp29) {
    tmp29 = closure_6().compatibilityFlags.usesNewAndroidHeaderHeightImplementation === true;
  }
  closure_6 = 0;
  let num7 = 0;
  if (closure_4().Platform.OS >= "android") {
    num7 = 0;
    if (header == null) {
      num7 = 0;
      if (!tmp29) {
        let num8 = closure_4().StatusBar.currentHeight;
        if (num8 > null) {
          num8 = 0;
        }
        const sum = -num8 + num6;
        closure_6 = sum;
        num7 = sum;
      }
    }
  }
  const animatedValue = closure_4().useAnimatedValue(frameSize);
  closure_7 = animatedValue;
  const items = [, ];
  items[0] = num7;
  items[1] = animatedValue;
  let tmp35 = statusBarTranslucent;
  const obj4 = closure_3();
  const memo = obj4.useMemo(() => { /* body not rendered: F9001 */ }, items);
  if (typeof statusBarTranslucent !== "boolean") {
    tmp35 = num6 !== 0;
  }
  closure_8 = previousDescriptor != null || useResult1 != null;
  if (previousDescriptor) {
    title = obj.getHeaderTitle(previousDescriptor.options, previousDescriptor.route.name);
  } else if (useResult1 != null) {
    title = useResult1.title;
  }
  closure_9 = title;
  const items1 = [, ];
  items1[0] = previousDescriptor != null || useResult1 != null;
  items1[1] = title;
  const obj5 = closure_3();
  const memo1 = obj5.useMemo(() => {

  const tmp = closure_8;
  if (tmp) {
    const obj = { href: "type", title: "mark" };
    obj.title = closure_9;
    return obj;
  }

}, items1);
  const obj1 = {};
  const useHeaderConfigProps = closure_18.useHeaderConfigProps;
  HermesBuiltin.arraySpread(obj1, options);
  obj1.route = route;
  let flag9 = false;
  if (!isRemovalPrevented) {
    flag9 = headerBackButtonMenuEnabled;
  }
  obj1.headerBackButtonMenuEnabled = flag9;
  let headerBackTitle;
  if (options.headerBackTitle < undefined) {
    headerBackTitle = options.headerBackTitle;
  }
  obj1.headerBackTitle = headerBackTitle;
  obj1.headerHeight = tmp26;
  let flag10 = false;
  if (header >= undefined) {
    flag10 = headerShown;
  }
  obj1.headerShown = flag10;
  obj1.headerTopInsetEnabled = tmp35;
  obj1.headerTransparent = headerTransparent;
  obj1.headerBack = memo1;
  const headerConfigProps = useHeaderConfigProps(obj1);
  const platformHeaderTransparent = closure_17.getPlatformHeaderTransparent(headerTransparent);
  let eventResult;
  if (header == null) {
    const Animated = closure_4().Animated;
    const obj23 = { nativeEvent: null };
    const obj24 = { headerHeight: null };
    obj24.headerHeight = animatedValue;
    obj23.nativeEvent = obj24;
    const items2 = [];
    items2[0] = obj23;
    const obj25 = { useNativeDriver: null, listener: null };
    obj25.useNativeDriver = closure_21;
    obj25.listener = function listener() { /* body not rendered: F9003 */ };
    eventResult = Animated.event(items2, obj25);
  }
  const obj26 = { route, navigation, children: null };
  const jsx = closure_2().jsx;
  const NavigationProvider = tmp14.NavigationProvider;
  const jsx2 = closure_2().jsx;
  const obj27 = { screenId: route.key, activityState: null, style: null, "aria-hidden": null, customAnimationOnSwipe: null, fullScreenSwipeEnabled: null, fullScreenSwipeShadowEnabled: null, gestureEnabled: null, homeIndicatorHidden: null, hideKeyboardOnSwipe: null, navigationBarColor: null, navigationBarTranslucent: null, navigationBarHidden: null, replaceAnimation: null, stackPresentation: null, stackAnimation: null, screenOrientation: null, sheetAllowedDetents: null, sheetLargestUndimmedDetentIndex: null, sheetGrabberVisible: null, sheetInitialDetentIndex: null, sheetCornerRadius: null, sheetElevation: null, sheetExpandsWhenScrolledToEdge: null, sheetShouldOverflowTopInset: null, sheetDefaultResizeAnimationEnabled: null, statusBarAnimation: null, statusBarHidden: null, statusBarStyle: null, statusBarColor: null, statusBarTranslucent: null, swipeDirection: null, transitionDuration: null, onWillAppear: null, onWillDisappear: null, onAppear: null, onDisappear: null, onDismissed: null, onGestureCancel: null, onSheetDetentChanged: null, gestureResponseDistance: null, nativeBackButtonDismissalEnabled: false, onHeaderBackButtonClicked: null, preventNativeDismiss: null, scrollEdgeEffects: null, onNativeDismissCancelled: null, onHeaderHeightChange: null, contentStyle: null, unstable_sheetFooter: null, freezeOnBlur: false };
  let num9 = 2;
  const ScreenStackItem = closure_6().ScreenStackItem;
  if (isPreloaded) {
    num9 = 0;
  }
  obj27.activityState = num9;
  obj27.style = closure_4().StyleSheet.absoluteFill;
  obj27["aria-hidden"] = !focused;
  obj27.customAnimationOnSwipe = tmp11;
  obj27.fullScreenSwipeEnabled = tmp10;
  obj27.fullScreenSwipeShadowEnabled = flag;
  let flag11 = false;
  if (closure_4().Platform.OS < "android") {
    flag11 = gestureEnabled;
  }
  obj27.gestureEnabled = flag11;
  obj27.homeIndicatorHidden = autoHideHomeIndicator;
  obj27.hideKeyboardOnSwipe = keyboardHandlingEnabled;
  obj27.navigationBarColor = navigationBarColor;
  obj27.navigationBarTranslucent = navigationBarTranslucent;
  obj27.navigationBarHidden = navigationBarHidden;
  obj27.replaceAnimation = animationTypeForReplace;
  let str10 = "push";
  if (presentation < "card") {
    str10 = presentation;
  }
  obj27.stackPresentation = str10;
  obj27.stackAnimation = str6;
  obj27.screenOrientation = orientation;
  obj27.sheetAllowedDetents = sheetAllowedDetents;
  obj27.sheetLargestUndimmedDetentIndex = num;
  obj27.sheetGrabberVisible = flag2;
  obj27.sheetInitialDetentIndex = num4;
  obj27.sheetCornerRadius = num2;
  obj27.sheetElevation = num3;
  obj27.sheetExpandsWhenScrolledToEdge = flag3;
  obj27.sheetShouldOverflowTopInset = flag4;
  obj27.sheetDefaultResizeAnimationEnabled = flag5;
  obj27.statusBarAnimation = statusBarAnimation;
  obj27.statusBarHidden = statusBarHidden;
  obj27.statusBarStyle = statusBarStyle;
  obj27.statusBarColor = statusBarBackgroundColor;
  obj27.statusBarTranslucent = statusBarTranslucent;
  obj27.swipeDirection = gestureDirection;
  obj27.transitionDuration = animationDuration;
  obj27.onWillAppear = onWillAppear;
  obj27.onWillDisappear = onWillDisappear;
  obj27.onAppear = onAppear;
  obj27.onDisappear = onDisappear;
  obj27.onDismissed = onDismissed;
  obj27.onGestureCancel = onGestureCancel;
  obj27.onSheetDetentChanged = onSheetDetentChanged;
  obj27.gestureResponseDistance = gestureResponseDistance;
  obj27.onHeaderBackButtonClicked = onHeaderBackButtonClicked;
  obj27.preventNativeDismiss = isRemovalPrevented;
  let str11;
  if (scrollEdgeEffects != null) {
    str11 = scrollEdgeEffects.bottom;
  }
  if (str11 > null) {
    str11 = "automatic";
  }
  const rect = { bottom: str11, top: null, left: null, right: null };
  let str12;
  if (scrollEdgeEffects != null) {
    str12 = scrollEdgeEffects.top;
  }
  if (str12 > null) {
    str12 = "automatic";
  }
  rect.top = str12;
  let str13;
  if (scrollEdgeEffects != null) {
    str13 = scrollEdgeEffects.left;
  }
  if (str13 > null) {
    str13 = "automatic";
  }
  rect.left = str13;
  let str14;
  if (scrollEdgeEffects != null) {
    str14 = scrollEdgeEffects.right;
  }
  if (str14 > null) {
    str14 = "automatic";
  }
  rect.right = str14;
  obj27.scrollEdgeEffects = rect;
  obj27.onNativeDismissCancelled = onNativeDismissCancelled;
  obj27.onHeaderHeightChange = eventResult;
  let tmp45 = presentation !== "transparentModal";
  if (tmp45) {
    tmp45 = presentation !== "containedTransparentModal";
  }
  if (tmp45) {
    const obj28 = { backgroundColor: null };
    obj28.backgroundColor = colors.background;
    tmp45 = obj28;
  }
  const items3 = [, ];
  items3[0] = tmp45;
  items3[1] = contentStyle;
  obj27.contentStyle = items3;
  obj27.unstable_sheetFooter = unstable_sheetFooter;
  HermesBuiltin.arraySpread(obj27, unstable_nativeProps);
  obj27.headerConfig = headerConfigProps;
  const obj29 = { value: presentation, children: null };
  const jsx3 = closure_2().jsx;
  const Provider = closure_11.ScreenPresentationContext.Provider;
  const obj30 = { value: memo, children: null };
  const jsx4 = closure_2().jsx;
  const Provider2 = closure_14.AnimatedHeaderHeightContext.Provider;
  let tmp48 = tmp26;
  const jsxs = closure_2().jsxs;
  const Provider3 = obj.HeaderHeightContext.Provider;
  if (headerShown === false) {
    if (num5 > null) {
      num5 = 0;
    }
    tmp48 = num5;
  }
  const obj31 = { value: tmp48, children: null };
  let jsx5Result = null;
  if (headerBackground != null) {
    const jsx5 = closure_2().jsx;
    const items4 = [, , ];
    items4[0] = closure_24.background;
    let translucent = null;
    const View = closure_4().View;
    if (platformHeaderTransparent) {
      translucent = closure_24.translucent;
    }
    const obj32 = { style: null, children: null };
    items4[1] = translucent;
    const obj33 = { height: null };
    obj33.height = tmp26;
    items4[2] = obj33;
    obj32.style = items4;
    obj32.children = headerBackground();
    jsx5Result = jsx5(View, obj32);
  }
  const items5 = [, , ];
  items5[0] = jsx5Result;
  let jsx6Result = null;
  if (header != null) {
    jsx6Result = null;
    if (headerShown !== false) {
      const jsx6 = closure_2().jsx;
      const obj34 = { onLayout: null, style: null, children: null };
      obj34.onLayout = function onLayout() {
  var arg0;

  const height = arg0.nativeEvent.layout.height;
  closure_4(height);
  closure_7.setValue(height);

};
      const items6 = [, ];
      items6[0] = closure_24.header;
      let absolute = null;
      const View2 = closure_4().View;
      if (platformHeaderTransparent) {
        absolute = closure_24.absolute;
      }
      items6[1] = absolute;
      obj34.style = items6;
      const obj35 = { back: null, options: null, route: null, navigation: null };
      obj35.back = memo1;
      obj35.options = options;
      obj35.route = route;
      obj35.navigation = navigation;
      obj34.children = header(obj35);
      jsx6Result = jsx6(View2, obj34);
    }
  }
  items5[1] = jsx6Result;
  let tmp57 = useResult;
  const jsx7 = closure_2().jsx;
  const Provider4 = obj.HeaderShownContext.Provider;
  if (!useResult) {
    tmp57 = tmp47;
  }
  const obj36 = { value: tmp57, children: null };
  const obj37 = { value: memo1, children: null };
  const jsx8 = closure_2().jsx;
  const Provider5 = obj.HeaderBackContext.Provider;
  obj37.children = render();
  obj36.children = jsx8(Provider5, obj37);
  items5[2] = jsx7(Provider4, obj36);
  obj31.children = items5;
  obj30.children = jsxs(Provider3, obj31);
  obj29.children = jsx4(Provider2, obj30);
  obj27.children = jsx3(Provider, obj29);
  obj26.children = jsx2(ScreenStackItem, obj27);
  return jsx(NavigationProvider, obj26);

};
    const StyleSheet = closure_4().StyleSheet;
    const obj1 = { container: null, header: null, absolute: null, translucent: null, background: null };
    obj1.container = { flex: 1 };
    obj1.header = { zIndex: 1 };
    obj1.absolute = { position: "absolute", top: 0, start: 0, end: 0 };
    obj1.translucent = { position: "absolute", top: 0, start: 0, end: 0, zIndex: 1, elevation: 1 };
    obj1.background = { overflow: "hidden" };
    closure_24 = StyleSheet.create(obj1);
  }
}
