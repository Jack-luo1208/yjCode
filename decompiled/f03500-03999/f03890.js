function VirtualizedList(arg0) {
  let onViewableItemsChanged;
  let viewabilityConfig;
  const obj = new closure_24(arg0, tmp5, tmp4, tmp3, tmp2, tmp);
  closure_0 = obj;
  obj._getScrollMetrics = function _getScrollMetrics() { /* body not rendered: F8222 */ };
  obj._getOutermostParentListRef = function _getOutermostParentListRef() { /* body not rendered: F8223 */ };
  obj._registerAsNestedChild = function _registerAsNestedChild() { /* body not rendered: F8224 */ };
  obj._unregisterAsNestedChild = function _unregisterAsNestedChild() { /* body not rendered: F8225 */ };
  obj._onUpdateSeparators = function _onUpdateSeparators() { /* body not rendered: F8226 */ };
  obj._getSpacerKey = function _getSpacerKey() { /* body not rendered: F8227 */ };
  obj._cellRefs = {};
  obj._listMetrics = new closure_5.default();
  obj._footerLength = 0;
  obj._hasTriggeredInitialScrollToIndex = false;
  obj._hasInteracted = false;
  obj._hasMore = false;
  obj._hasWarned = {};
  obj._headerLength = 0;
  obj._hiPriInProgress = false;
  const _default = new closure_5.default();
  obj._indicesToKeys = new Map();
  obj._lastFocusedCellKey = null;
  const map = new Map();
  obj._nestedChildLists = new closure_3.default();
  obj._offsetFromParentVirtualizedList = 0;
  obj._pendingViewabilityUpdate = false;
  obj._prevParentOffset = 0;
  obj._scrollMetrics = { crossAxisLength: 0, dOffset: 0, dt: 10, offset: 0, timestamp: 0, velocity: 0, visibleLength: 0, zoomScale: 1 };
  obj._scrollRef = null;
  obj._sentStartForContentLength = 0;
  obj._sentEndForContentLength = 0;
  obj._updateCellsToRenderTimeoutID = null;
  obj._viewabilityTuples = [];
  obj._captureScrollRef = function _captureScrollRef() { /* body not rendered: F8228 */ };
  obj._defaultRenderScrollComponent = function _defaultRenderScrollComponent() { /* body not rendered: F8229 */ };
  obj._onCellLayout = function _onCellLayout() { /* body not rendered: F8230 */ };
  obj._onCellFocusCapture = function _onCellFocusCapture() { /* body not rendered: F8231 */ };
  obj._onCellUnmount = function _onCellUnmount() { /* body not rendered: F8232 */ };
  obj._onLayout = function _onLayout() { /* body not rendered: F8233 */ };
  obj._onLayoutEmpty = function _onLayoutEmpty() { /* body not rendered: F8234 */ };
  obj._onLayoutFooter = function _onLayoutFooter() { /* body not rendered: F8235 */ };
  obj._onLayoutHeader = function _onLayoutHeader() { /* body not rendered: F8236 */ };
  obj._onContentSizeChange = function _onContentSizeChange() { /* body not rendered: F8237 */ };
  obj._convertParentScrollMetrics = function _convertParentScrollMetrics() { /* body not rendered: F8238 */ };
  obj._onScroll = function _onScroll() { /* body not rendered: F8239 */ };
  obj._onScrollBeginDrag = function _onScrollBeginDrag() { /* body not rendered: F8240 */ };
  obj._onScrollEndDrag = function _onScrollEndDrag() { /* body not rendered: F8241 */ };
  obj._onMomentumScrollBegin = function _onMomentumScrollBegin() { /* body not rendered: F8242 */ };
  obj._onMomentumScrollEnd = function _onMomentumScrollEnd() { /* body not rendered: F8243 */ };
  obj._updateCellsToRender = function _updateCellsToRender() { /* body not rendered: F8244 */ };
  obj._createViewToken = function _createViewToken() { /* body not rendered: F8245 */ };
  obj._getNonViewportRenderRegions = function _getNonViewportRenderRegions() { /* body not rendered: F8246 */ };
  const _default1 = new closure_3.default();
  obj._checkProps(arg0);
  obj._fillRateHelper = new closure_4.default(obj._listMetrics);
  const props = obj.props;
  const _default2 = new closure_4.default(obj._listMetrics);
  if (obj.props.viewabilityConfigCallbackPairs) {
    const prop = props.viewabilityConfigCallbackPairs;
    obj._viewabilityTuples = prop.map(() => { /* body not rendered: F8247 */ });
  } else {
    ({ onViewableItemsChanged, viewabilityConfig } = props);
    if (onViewableItemsChanged) {
      const _viewabilityTuples = obj._viewabilityTuples;
      const obj1 = { viewabilityHelper: null, onViewableItemsChanged: null };
      const self = this;
      const self2 = this;
      const push = _viewabilityTuples.push;
      const _default3 = new closure_6.default(viewabilityConfig);
      obj1.viewabilityHelper = _default3;
      obj1.onViewableItemsChanged = onViewableItemsChanged;
      push(obj1);
    }
  }
  const obj3 = closure_23;
  const _initialRenderRegionResult = closure_23._initialRenderRegion(arg0);
  const maintainVisibleContentPosition = obj.props.maintainVisibleContentPosition;
  let num;
  if (maintainVisibleContentPosition != null) {
    num = maintainVisibleContentPosition.minIndexForVisible;
  }
  if (num > null) {
    num = 0;
  }
  const obj5 = { cellsAroundViewport: _initialRenderRegionResult, renderMask: obj3._createRenderMask(arg0, _initialRenderRegionResult), firstVisibleItemKey: null, pendingScrollUpdateCount: null };
  const props2 = obj.props;
  let _getItemKeyResult = null;
  if (props2.getItemCount(obj.props.data) > num) {
    _getItemKeyResult = obj3._getItemKey(obj.props, num);
  }
  obj5.firstVisibleItemKey = _getItemKeyResult;
  let num2 = 0;
  if (obj.props.initialScrollIndex != null) {
    num2 = 0;
    if (obj.props.initialScrollIndex > 0) {
      num2 = 1;
    }
  }
  obj5.pendingScrollUpdateCount = num2;
  obj.state = obj5;
  return obj;
}
