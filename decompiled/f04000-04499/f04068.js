function render() {
  let VScrollContentViewNativeComponent;
  let VScrollViewNativeComponent;
  let alwaysBounceVertical;
  let flag2;
  let horizontal;
  const self = this;
  closure_2 = this;
  if (this.props.horizontal === true) {
    VScrollViewNativeComponent = closure_1.HScrollViewNativeComponent;
  } else {
    VScrollViewNativeComponent = closure_2.VScrollViewNativeComponent;
  }
  if (this.props.horizontal === true) {
    VScrollContentViewNativeComponent = closure_1.HScrollContentViewNativeComponent;
  } else {
    VScrollContentViewNativeComponent = closure_2.VScrollContentViewNativeComponent;
  }
  let contentContainerHorizontal = tmp2;
  if (contentContainerHorizontal) {
    contentContainerHorizontal = closure_28.contentContainerHorizontal;
  }
  const items = [, ];
  items[0] = contentContainerHorizontal;
  items[1] = self.props.contentContainerStyle;
  let tmp8 = null;
  if (self.props.onContentSizeChange != null) {
    const obj = { onLayout: null };
    obj.onLayout = self._handleContentOnLayout;
    tmp8 = obj;
  }
  const stickyHeaderIndices = self.props.stickyHeaderIndices;
  closure_1 = stickyHeaderIndices;
  const children = self.props.children;
  closure_0 = children;
  const Children = closure_24.Children;
  const toArrayResult = Children.toArray(children);
  closure_0 = toArrayResult;
  let tmp9 = toArrayResult;
  if (stickyHeaderIndices <= null) {
    tmp9 = toArrayResult;
    if (stickyHeaderIndices.length > 0) {
      const mapped = toArrayResult.map(function() { /* body not rendered: F8352 */ });
      closure_0 = mapped;
      tmp9 = mapped;
    }
  }
  const tmp11 = closure_25;
  const tmp12 = closure_17;
  const obj1 = { value: this.props.horizontal === true ? tmp12.HORIZONTAL : tmp12.VERTICAL, children: tmp9 };
  const jsxResult = closure_25.jsx(closure_18.default.Provider, obj1);
  closure_0 = jsxResult;
  let isArray = Array.isArray(stickyHeaderIndices);
  if (isArray) {
    isArray = stickyHeaderIndices.length > 0;
  }
  const obj8 = {};
  const jsx = tmp11.jsx;
  const tmp15 = self.props.maintainVisibleContentPosition != null || self.props.snapToAlignment != null;
  HermesBuiltin.arraySpread(obj8, tmp8);
  const _innerView = self._innerView;
  obj8.ref = _innerView.getForwardingRef(self.props.innerViewRef);
  obj8.style = items;
  let flag = false;
  if (!isArray) {
    flag = self.props.removeClippedSubviews;
  }
  obj8.removeClippedSubviews = flag;
  obj8.collapsable = false;
  obj8.collapsableChildren = !tmp15;
  obj8.children = jsxResult;
  const jsxResult1 = jsx(VScrollContentViewNativeComponent, obj8);
  if (self.props.alwaysBounceHorizontal < undefined) {
    horizontal = self.props.alwaysBounceHorizontal;
  } else {
    horizontal = self.props.horizontal;
  }
  if (self.props.alwaysBounceVertical < undefined) {
    alwaysBounceVertical = self.props.alwaysBounceVertical;
  } else {
    alwaysBounceVertical = !self.props.horizontal;
  }
  const tmp18 = closure_28;
  const tmp19 = this.props.horizontal === true ? tmp18.baseHorizontal : tmp18.baseVertical;
  const props = self.props;
  const experimental_endDraggingSensitivityMultiplier = props.experimental_endDraggingSensitivityMultiplier;
  const obj9 = {};
  HermesBuiltin.arraySpread(obj9, HermesBuiltin.arraySpread({}, props, Object.assign({ experimental_endDraggingSensitivityMultiplier: 0 })));
  obj9.alwaysBounceHorizontal = horizontal;
  obj9.alwaysBounceVertical = alwaysBounceVertical;
  const tmp21 = closure_9;
  const _default = closure_9.default;
  obj9.style = _default.compose(tmp19, self.props.style);
  obj9.onContentSizeChange = null;
  ({ _handleLayout: obj4.onLayout, _handleMomentumScrollBegin: obj4.onMomentumScrollBegin, _handleMomentumScrollEnd: obj4.onMomentumScrollEnd, _handleResponderGrant: obj4.onResponderGrant, _handleResponderReject: obj4.onResponderReject, _handleResponderRelease: obj4.onResponderRelease, _handleResponderTerminationRequest: obj4.onResponderTerminationRequest, _handleScrollBeginDrag: obj4.onScrollBeginDrag, _handleScrollEndDrag: obj4.onScrollEndDrag, _handleScrollShouldSetResponder: obj4.onScrollShouldSetResponder, _handleStartShouldSetResponder: obj4.onStartShouldSetResponder, _handleStartShouldSetResponderCapture: obj4.onStartShouldSetResponderCapture, _handleTouchEnd: obj4.onTouchEnd, _handleTouchMove: obj4.onTouchMove, _handleTouchStart: obj4.onTouchStart, _handleTouchCancel: obj4.onTouchCancel, _handleScroll: obj4.onScroll } = self);
  obj9.endDraggingSensitivityMultiplier = experimental_endDraggingSensitivityMultiplier;
  let num3 = 1;
  if (!isArray) {
    num3 = self.props.scrollEventThrottle;
  }
  obj9.scrollEventThrottle = num3;
  if (self.props.onMomentumScrollBegin) {
    flag2 = true;
  } else {
    flag2 = false;
  }
  obj9.sendMomentumEvents = flag2;
  obj9.snapToStart = self.props.snapToStart !== false;
  obj9.snapToEnd = self.props.snapToEnd !== false;
  obj9.pagingEnabled = self.props.pagingEnabled === true || self.props.snapToInterval != null || self.props.snapToOffsets != null;
  const decelerationRate = self.props.decelerationRate;
  if (decelerationRate <= null) {
    obj9.decelerationRate = closure_15.default(decelerationRate);
  }
  const refreshControl = self.props.refreshControl;
  const _scrollView = self._scrollView;
  const forwardingRef = _scrollView.getForwardingRef(self.props.scrollViewRef);
  if (refreshControl <= null) {
    const defaultResult = closure_8.default(closure_7.default(obj9.style));
    const obj10 = { style: null };
    const inner = defaultResult.inner;
    const cloneElement = closure_23.cloneElement;
    const _default2 = tmp21.default;
    obj10.style = _default2.compose(tmp19, defaultResult.outer);
    const obj11 = {};
    const jsx3 = tmp11.jsx;
    HermesBuiltin.arraySpread(obj11, obj9);
    let flag3 = obj9.nestedScrollEnabled;
    if (flag3 > null) {
      flag3 = true;
    }
    obj11.nestedScrollEnabled = flag3;
    const _default3 = tmp21.default;
    obj11.style = _default3.compose(tmp19, inner);
    obj11.ref = forwardingRef;
    obj11.children = jsxResult1;
    return cloneElement(refreshControl, obj10, jsx3(VScrollViewNativeComponent, obj11));
  } else {
    const obj12 = {};
    const jsx2 = tmp11.jsx;
    HermesBuiltin.arraySpread(obj12, obj9);
    obj12.ref = forwardingRef;
    obj12.children = jsxResult1;
    return jsx2(VScrollViewNativeComponent, obj12);
  }
}
