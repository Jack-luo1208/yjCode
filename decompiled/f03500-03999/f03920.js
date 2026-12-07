function render() {
  let ListEmptyComponent;
  let ListFooterComponent;
  let ListHeaderComponent;
  let data;
  let horizontal;
  let inverted;
  let style;
  const self = this;
  this._checkProps(this.props);
  ({ ListEmptyComponent, ListFooterComponent, ListHeaderComponent } = this.props);
  let tmp2 = null;
  ({ data, horizontal } = this.props);
  if (this.props.inverted) {
    const tmp4 = closure_1_21;
    tmp2 = closure_1_9.horizontalOrDefault(self.props.horizontal) ? tmp4.horizontallyInverted : tmp4.verticallyInverted;
  }
  const items = [];
  let self2 = this;
  const set = new Set(self.props.stickyHeaderIndices);
  const items1 = [];
  if (ListHeaderComponent) {
    if (set.has(0)) {
      items1.push(0);
    }
    let jsxResult = ListHeaderComponent;
    if (!closure_1_13.isValidElement(ListHeaderComponent)) {
      jsxResult = closure_1_17.jsx(ListHeaderComponent, {});
    }
    const obj1 = { cellKey: null, children: null };
    const push = items.push;
    const jsx = closure_1_17.jsx;
    const VirtualizedListCellContextProvider = closure_1_8.VirtualizedListCellContextProvider;
    obj1.cellKey = `${self._getCellKey()}-header`;
    const obj15 = { collapsable: false, onLayout: null, style: null, children: null };
    obj15.onLayout = self._onLayoutHeader;
    const StyleSheet = closure_1_15.StyleSheet;
    const jsx2 = closure_1_17.jsx;
    const View = closure_1_15.View;
    obj15.style = StyleSheet.compose(tmp2, self.props.ListHeaderComponentStyle);
    obj15.children = jsxResult;
    obj1.children = jsx2(View, obj15);
    push(jsx(VirtualizedListCellContextProvider, obj1, "$header"));
  }
  const props = self.props;
  const itemCount = props.getItemCount(data);
  if (itemCount >= 0) {
    if (ListEmptyComponent) {
      let jsxResult1 = ListEmptyComponent;
      if (!closure_1_13.isValidElement(ListEmptyComponent)) {
        jsxResult1 = closure_1_17.jsx(ListEmptyComponent, {});
      }
      const obj16 = { cellKey: null, children: null };
      const push2 = items.push;
      const jsx3 = closure_1_17.jsx;
      const VirtualizedListCellContextProvider2 = closure_1_8.VirtualizedListCellContextProvider;
      obj16.cellKey = `${self._getCellKey()}-empty`;
      obj16.children = self._renderEmptyComponent(jsxResult1, tmp2);
      push2(jsx3(VirtualizedListCellContextProvider2, obj16, "$empty"));
    }
  }
  if (itemCount > 0) {
    closure_1_19 = false;
    closure_1_20 = "";
    const renderMask = self.state.renderMask;
    const _getSpacerKeyResult = self._getSpacerKey(!horizontal);
    const enumerateRegionsResult = renderMask.enumerateRegions();
    let isSpacer;
    if (enumerateRegionsResult[enumerateRegionsResult.length - 1] != null) {
      isSpacer = tmp69.isSpacer;
    }
    let tmp25 = null;
    if (isSpacer) {
      tmp25 = tmp69;
    }
    const iter = enumerateRegionsResult[Symbol.iterator]();
    const nextResult = iter.next();
    while (iter < undefined) {
      let tmp70 = nextResult;
      if (nextResult.isSpacer) {
        if (self.props.disableVirtualization) {
          continue;
        } else {
          let last;
          let tmp36 = nextResult;
          let tmp37 = tmp70 === tmp25 && !self.props.getItemLayout;
          if (tmp37) {
            let tmp39 = closure_1_0;
            let tmp40 = nextResult;
            let _listMetrics = self._listMetrics;
            let diff = tmp70.first - 1;
            last = closure_1_0.default(diff, tmp70.last, _listMetrics.getHighestMeasuredCellIndex());
          } else {
            let tmp38 = nextResult;
            last = tmp70.last;
          }
          let _listMetrics2 = self._listMetrics;
          let tmp42 = nextResult;
          let _listMetrics3 = self._listMetrics;
          let cellMetricsApprox = _listMetrics2.getCellMetricsApprox(tmp70.first, self.props);
          let cellMetricsApprox1 = _listMetrics3.getCellMetricsApprox(last, self.props);
          let tmp44 = closure_1_17;
          let tmp45 = closure_1_17;
          let tmp46 = closure_1_15;
          let obj17 = { style: null };
          let obj18 = {};
          obj18[_getSpacerKeyResult] = cellMetricsApprox1.offset + cellMetricsApprox1.length - cellMetricsApprox.offset;
          obj17.style = obj18;
          let _HermesInternal = HermesInternal;
          let arr8 = items.push(closure_1_17.jsx(closure_1_15.View, obj17, "$spacer-" + tmp70.first));
        }
      } else {
        let tmp30 = nextResult;
        self2 = self;
        let tmp31 = items;
        let tmp32 = items1;
        let tmp33 = set;
        let tmp34 = tmp2;
        let _pushCellsResult = self._pushCells(items, items1, set, tmp70.first, tmp70.last, tmp2);
      }
      continue;
    }
    if (!self._hasWarned.keys) {
      const tmp48 = closure_1_19;
      if (tmp48) {
        const _console = console;
        console.warn("VirtualizedList: missing keys for items, make sure to specify a key or id property on each item or provide a custom keyExtractor.", closure_1_20);
        self._hasWarned.keys = true;
      }
    }
  }
  if (ListFooterComponent) {
    let jsxResult2 = ListFooterComponent;
    if (!closure_1_13.isValidElement(ListFooterComponent)) {
      jsxResult2 = closure_1_17.jsx(ListFooterComponent, {});
    }
    const obj19 = { cellKey: null, children: null };
    const push3 = items.push;
    const jsx4 = closure_1_17.jsx;
    const VirtualizedListCellContextProvider3 = closure_1_8.VirtualizedListCellContextProvider;
    obj19.cellKey = self._getFooterCellKey();
    const obj20 = { onLayout: null, style: null, children: null };
    obj20.onLayout = self._onLayoutFooter;
    const StyleSheet2 = closure_1_15.StyleSheet;
    const jsx5 = closure_1_17.jsx;
    const View2 = closure_1_15.View;
    obj20.style = StyleSheet2.compose(tmp2, self.props.ListFooterComponentStyle);
    obj20.children = jsxResult2;
    obj19.children = jsx5(View2, obj20);
    push3(jsx4(VirtualizedListCellContextProvider3, obj19, "$footer"));
  }
  const obj21 = {};
  HermesBuiltin.arraySpread(obj21, self.props);
  ({ _onContentSizeChange: obj9.onContentSizeChange, _onLayout: obj9.onLayout, _onScroll: obj9.onScroll, _onScrollBeginDrag: obj9.onScrollBeginDrag, _onScrollEndDrag: obj9.onScrollEndDrag, _onMomentumScrollBegin: obj9.onMomentumScrollBegin, _onMomentumScrollEnd: obj9.onMomentumScrollEnd } = self);
  let num2 = self.props.scrollEventThrottle;
  if (num2 > null) {
    num2 = 0.0001;
  }
  obj21.scrollEventThrottle = num2;
  if (self.props.invertStickyHeaders < undefined) {
    inverted = self.props.invertStickyHeaders;
  } else {
    inverted = self.props.inverted;
  }
  obj21.invertStickyHeaders = inverted;
  obj21.stickyHeaderIndices = items1;
  if (tmp2) {
    const items2 = [, ];
    items2[0] = tmp2;
    items2[1] = self.props.style;
    style = items2;
  } else {
    style = self.props.style;
  }
  obj21.style = style;
  obj21.isInvertedVirtualizedList = self.props.inverted;
  let tmp61;
  if (self.props.maintainVisibleContentPosition != null) {
    const obj22 = {};
    HermesBuiltin.arraySpread(obj22, self.props.maintainVisibleContentPosition);
    let num3 = 0;
    const minIndexForVisible = self.props.maintainVisibleContentPosition.minIndexForVisible;
    if (self.props.ListHeaderComponent) {
      num3 = 1;
    }
    obj22.minIndexForVisible = minIndexForVisible + num3;
    tmp61 = obj22;
  }
  obj21.maintainVisibleContentPosition = tmp61;
  self._hasMore = self.state.cellsAroundViewport.last < itemCount - 1;
  const obj23 = { value: null, children: null };
  const jsx6 = closure_1_17.jsx;
  const VirtualizedListContextProvider = closure_1_8.VirtualizedListContextProvider;
  obj23.value = { cellKey: null, getScrollMetrics: self._getScrollMetrics, horizontal: closure_1_9.horizontalOrDefault(self.props.horizontal), getOutermostParentListRef: self._getOutermostParentListRef, registerAsNestedChild: self._registerAsNestedChild, unregisterAsNestedChild: self._unregisterAsNestedChild };
  let _defaultRenderScrollComponent = self.props.renderScrollComponent;
  const cloneElement = closure_1_13.cloneElement;
  const obj24 = { cellKey: null, getScrollMetrics: self._getScrollMetrics, horizontal: closure_1_9.horizontalOrDefault(self.props.horizontal), getOutermostParentListRef: self._getOutermostParentListRef, registerAsNestedChild: self._registerAsNestedChild, unregisterAsNestedChild: self._unregisterAsNestedChild };
  const tmp64 = closure_1_17;
  if (!_defaultRenderScrollComponent) {
    _defaultRenderScrollComponent = self._defaultRenderScrollComponent;
  }
  const obj25 = { ref: self._captureScrollRef };
  obj23.children = cloneElement(_defaultRenderScrollComponent(obj21), obj25, items);
  const jsx6Result = jsx6(VirtualizedListContextProvider, obj23);
  if (self.props.debug) {
    const obj26 = { style: null, children: null };
    obj26.style = closure_1_21.debug;
    const items3 = [, ];
    items3[0] = jsx6Result;
    const jsxs = tmp64.jsxs;
    const View3 = closure_1_15.View;
    items3[1] = self._renderDebugOverlay();
    obj26.children = items3;
    return jsxs(View3, obj26);
  } else {
    return jsx6Result;
  }
}
