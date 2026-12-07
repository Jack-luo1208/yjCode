function f764(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  try {
    const _Object = Object;
  } catch (e) {
    const _Object2 = Object;
    const obj = { enumerable: true, get: null };
    obj.get = function get() { /* body not rendered: F5678 */ };
    Object.defineProperty(exports, "default", obj);
    const _Object3 = Object;
    const obj1 = { enumerable: true, get: null };
    obj1.get = function get() { /* body not rendered: F5679 */ };
    Object.defineProperty(exports, "__INTERNAL_VIEW_CONFIG", obj1);
    const _module = require(dependencyMap[0]);
    const _module1 = require(dependencyMap[1]);
    const obj7 = { uiViewClassName: "RNSModalScreen", directEventTypes: null, validAttributes: null };
    const obj8 = { topAppear: null, topDisappear: null, topDismissed: null, topNativeDismissCancelled: null, topWillAppear: null, topWillDisappear: null, topHeaderHeightChange: null, topTransitionProgress: null, topGestureCancel: null, topHeaderBackButtonClicked: null, topSheetDetentChanged: null };
    obj8.topAppear = { registrationName: "onAppear" };
    obj8.topDisappear = { registrationName: "onDisappear" };
    obj8.topDismissed = { registrationName: "onDismissed" };
    obj8.topNativeDismissCancelled = { registrationName: "onNativeDismissCancelled" };
    obj8.topWillAppear = { registrationName: "onWillAppear" };
    obj8.topWillDisappear = { registrationName: "onWillDisappear" };
    obj8.topHeaderHeightChange = { registrationName: "onHeaderHeightChange" };
    obj8.topTransitionProgress = { registrationName: "onTransitionProgress" };
    obj8.topGestureCancel = { registrationName: "onGestureCancel" };
    obj8.topHeaderBackButtonClicked = { registrationName: "onHeaderBackButtonClicked" };
    obj8.topSheetDetentChanged = { registrationName: "onSheetDetentChanged" };
    obj7.directEventTypes = obj8;
    const obj9 = { screenId: true, sheetAllowedDetents: true, sheetLargestUndimmedDetent: true, sheetGrabberVisible: true, sheetCornerRadius: true, sheetExpandsWhenScrolledToEdge: true, sheetInitialDetent: true, sheetElevation: true, sheetShouldOverflowTopInset: true, sheetDefaultResizeAnimationEnabled: true, customAnimationOnSwipe: true, fullScreenSwipeEnabled: true, fullScreenSwipeShadowEnabled: true, homeIndicatorHidden: true, preventNativeDismiss: true, gestureEnabled: true, statusBarColor: null, statusBarHidden: true, screenOrientation: true, statusBarAnimation: true, statusBarStyle: true, statusBarTranslucent: true, gestureResponseDistance: true, stackPresentation: true, stackAnimation: true, transitionDuration: true, replaceAnimation: true, swipeDirection: true, hideKeyboardOnSwipe: true, activityState: true, navigationBarColor: null, navigationBarTranslucent: true, navigationBarHidden: true, nativeBackButtonDismissalEnabled: true, bottomScrollEdgeEffect: true, leftScrollEdgeEffect: true, rightScrollEdgeEffect: true, topScrollEdgeEffect: true, synchronousShadowStateUpdatesEnabled: true, iosOrientationInheritanceFixEnabled: true };
    const ConditionallyIgnoredEventHandlers = require(dependencyMap[2]).ConditionallyIgnoredEventHandlers;
    obj9.statusBarColor = require(dependencyMap[3]).colorAttribute;
    obj9.navigationBarColor = require(dependencyMap[3]).colorAttribute;
    HermesBuiltin.arraySpread(obj9, ConditionallyIgnoredEventHandlers({ onAppear: true, onDisappear: true, onDismissed: true, onNativeDismissCancelled: true, onWillAppear: true, onWillDisappear: true, onHeaderHeightChange: true, onTransitionProgress: true, onGestureCancel: true, onHeaderBackButtonClicked: true, onSheetDetentChanged: true }));
    obj7.validAttributes = obj9;
    closure_0 = obj7;
    closure_1 = _module1.get("RNSModalScreen", function() { /* body not rendered: F5680 */ });
  }
}
