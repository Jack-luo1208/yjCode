function _renderDebugOverlay() {
  let num;
  const self = this;
  const _listMetrics = this._listMetrics;
  const visibleLength = this._scrollMetrics.visibleLength;
  const result = visibleLength / (_listMetrics.getContentLength() || 1);
  closure_0 = result;
  const items = [];
  const props = self.props;
  const tmp = _listMetrics.getContentLength() || 1;
  const itemCount = props.getItemCount(self.props.data);
  for (let num = 0; num < itemCount; num = num + 1) {
    let _listMetrics2 = self._listMetrics;
    let cellMetricsApprox = _listMetrics2.getCellMetricsApprox(num, self.props);
    let tmp5 = num;
    if (cellMetricsApprox.isMounted) {
      let arr1 = items.push(cellMetricsApprox);
    }
  }
  const _listMetrics3 = self._listMetrics;
  const offset = _listMetrics3.getCellMetricsApprox(self.state.cellsAroundViewport.first, self.props).offset;
  const _listMetrics4 = self._listMetrics;
  const cellMetricsApprox1 = _listMetrics4.getCellMetricsApprox(self.state.cellsAroundViewport.last, self.props);
  const obj = { style: null, children: null };
  const items1 = [, ];
  ({ debugOverlayBase: arr3[0], debugOverlay: arr3[1] } = closure_21);
  obj.style = items1;
  const diff = cellMetricsApprox1.offset + cellMetricsApprox1.length - offset;
  const offset2 = self._scrollMetrics.offset;
  const visibleLength2 = self._scrollMetrics.visibleLength;
  const jsxs = closure_17.jsxs;
  const View = closure_15.View;
  const items2 = [, , ];
  items2[0] = items.map(function() { /* body not rendered: F8257 */ });
  const obj1 = { style: null };
  const items3 = [, , ];
  ({ debugOverlayBase: arr5[0], debugOverlayFrameLast: arr5[1] } = closure_21);
  items3[2] = { top: offset * result, height: diff * result };
  obj1.style = items3;
  items2[1] = closure_17.jsx(closure_15.View, obj1);
  const obj4 = { style: null };
  const items4 = [, , ];
  ({ debugOverlayBase: arr6[0], debugOverlayFrameVis: arr6[1] } = closure_21);
  items4[2] = { top: offset2 * result, height: visibleLength2 * result };
  obj4.style = items4;
  items2[2] = closure_17.jsx(closure_15.View, obj4);
  obj.children = items2;
  return jsxs(View, obj);
}
