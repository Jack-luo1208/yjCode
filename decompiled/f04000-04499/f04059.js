function ScrollView(arg0) {
  const tmp1 = new tmp(arg0, tmp4, tmp3, tmp2, new.target, tmp, this);
  closure_0 = tmp1;
  tmp1._scrollAnimatedValueAttachment = null;
  tmp1._stickyHeaderRefs = new Map();
  const map = new Map();
  tmp1._headerLayoutYs = new Map();
  tmp1._keyboardMetrics = null;
  tmp1._additionalScrollOffset = 0;
  tmp1._isTouching = false;
  tmp1._lastMomentumScrollBeginTime = 0;
  tmp1._lastMomentumScrollEndTime = 0;
  tmp1._observedScrollSinceBecomingResponder = false;
  tmp1._becameResponderWhileAnimating = false;
  tmp1._preventNegativeScrollOffset = null;
  tmp1._animated = null;
  tmp1._subscriptionKeyboardWillShow = null;
  tmp1._subscriptionKeyboardWillHide = null;
  tmp1._subscriptionKeyboardDidShow = null;
  tmp1._subscriptionKeyboardDidHide = null;
  tmp1.state = { layoutHeight: null };
  tmp1.getScrollResponder = function getScrollResponder() { /* body not rendered: F8313 */ };
  tmp1.getScrollableNode = function getScrollableNode() { /* body not rendered: F8314 */ };
  tmp1.getInnerViewNode = function getInnerViewNode() { /* body not rendered: F8315 */ };
  tmp1.getInnerViewRef = function getInnerViewRef() { /* body not rendered: F8316 */ };
  tmp1.getNativeScrollRef = function getNativeScrollRef() { /* body not rendered: F8317 */ };
  tmp1.scrollTo = function scrollTo() { /* body not rendered: F8318 */ };
  tmp1.scrollToEnd = function scrollToEnd() { /* body not rendered: F8319 */ };
  tmp1.flashScrollIndicators = function flashScrollIndicators() { /* body not rendered: F8320 */ };
  tmp1.scrollResponderScrollNativeHandleToKeyboard = function scrollResponderScrollNativeHandleToKeyboard() { /* body not rendered: F8321 */ };
  tmp1.scrollResponderZoomTo = function scrollResponderZoomTo() { /* body not rendered: F8322 */ };
  tmp1._inputMeasureAndScrollToKeyboard = function _inputMeasureAndScrollToKeyboard() { /* body not rendered: F8323 */ };
  tmp1._handleScroll = function _handleScroll() { /* body not rendered: F8324 */ };
  tmp1._handleLayout = function _handleLayout() { /* body not rendered: F8325 */ };
  tmp1._handleContentOnLayout = function _handleContentOnLayout() { /* body not rendered: F8326 */ };
  closure_129_0 = function() { /* body not rendered: F8327 */ };
  closure_129_1 = undefined;
  const map1 = new Map();
  const obj = { getForwardingRef: closure_21.default(() => { /* body not rendered: F8312 */ }), nativeInstance: null, publicInstance: null };
  closure_129_1 = obj;
  tmp1._innerView = obj;
  closure_130_0 = () => { /* body not rendered: F8328 */ };
  closure_130_1 = undefined;
  const obj1 = { getForwardingRef: closure_21.default(() => { /* body not rendered: F8312 */ }), nativeInstance: null, publicInstance: null };
  closure_130_1 = obj1;
  tmp1._scrollView = obj1;
  tmp1.scrollResponderKeyboardWillShow = function scrollResponderKeyboardWillShow() { /* body not rendered: F8329 */ };
  tmp1.scrollResponderKeyboardWillHide = function scrollResponderKeyboardWillHide() { /* body not rendered: F8330 */ };
  tmp1.scrollResponderKeyboardDidShow = function scrollResponderKeyboardDidShow() { /* body not rendered: F8331 */ };
  tmp1.scrollResponderKeyboardDidHide = function scrollResponderKeyboardDidHide() { /* body not rendered: F8332 */ };
  tmp1._handleMomentumScrollBegin = function _handleMomentumScrollBegin() { /* body not rendered: F8333 */ };
  tmp1._handleMomentumScrollEnd = function _handleMomentumScrollEnd() { /* body not rendered: F8334 */ };
  tmp1._handleScrollBeginDrag = function _handleScrollBeginDrag() { /* body not rendered: F8335 */ };
  tmp1._handleScrollEndDrag = function _handleScrollEndDrag() { /* body not rendered: F8336 */ };
  tmp1._isAnimating = function _isAnimating() { /* body not rendered: F8337 */ };
  tmp1._handleResponderGrant = function _handleResponderGrant() { /* body not rendered: F8338 */ };
  tmp1._handleResponderReject = function _handleResponderReject() { /* body not rendered: F8339 */ };
  tmp1._handleResponderRelease = function _handleResponderRelease() { /* body not rendered: F8340 */ };
  tmp1._handleResponderTerminationRequest = function _handleResponderTerminationRequest() { /* body not rendered: F8341 */ };
  tmp1._handleScrollShouldSetResponder = function _handleScrollShouldSetResponder() { /* body not rendered: F8342 */ };
  tmp1._handleStartShouldSetResponder = function _handleStartShouldSetResponder() { /* body not rendered: F8343 */ };
  tmp1._handleStartShouldSetResponderCapture = function _handleStartShouldSetResponderCapture() { /* body not rendered: F8344 */ };
  tmp1._keyboardIsDismissible = function _keyboardIsDismissible() { /* body not rendered: F8345 */ };
  tmp1._softKeyboardIsDetached = function _softKeyboardIsDetached() { /* body not rendered: F8346 */ };
  tmp1._keyboardEventsAreUnreliable = function _keyboardEventsAreUnreliable() { /* body not rendered: F8347 */ };
  tmp1._handleTouchEnd = function _handleTouchEnd() { /* body not rendered: F8348 */ };
  tmp1._handleTouchCancel = function _handleTouchCancel() { /* body not rendered: F8349 */ };
  tmp1._handleTouchStart = function _handleTouchStart() { /* body not rendered: F8350 */ };
  tmp1._handleTouchMove = function _handleTouchMove() { /* body not rendered: F8351 */ };
  const contentOffset = tmp1.props.contentOffset;
  let num;
  const Value = closure_3.default.Value;
  if (contentOffset != null) {
    num = contentOffset.y;
  }
  if (num > null) {
    num = 0;
  }
  const value = new Value(num);
  tmp1._scrollAnimatedValue = value;
  const _scrollAnimatedValue = tmp1._scrollAnimatedValue;
  const contentInset = tmp1.props.contentInset;
  let num2;
  const setOffset = _scrollAnimatedValue.setOffset;
  if (contentInset != null) {
    num2 = contentInset.top;
  }
  if (num2 > null) {
    num2 = 0;
  }
  setOffset(num2);
  return tmp1;
}
