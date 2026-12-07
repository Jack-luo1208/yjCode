function getDerivedStateFromProps(arg0, arg1) {
  const itemCount = arg0.getItemCount(arg0.data);
  const renderMask = arg1.renderMask;
  if (itemCount >= renderMask.numCells()) {
    return arg1;
  } else {
    let tmp9;
    const firstVisibleItemKey = arg1.firstVisibleItemKey;
    const maintainVisibleContentPosition = arg0.maintainVisibleContentPosition;
    let num;
    if (maintainVisibleContentPosition != null) {
      num = maintainVisibleContentPosition.minIndexForVisible;
    }
    if (num > null) {
      num = 0;
    }
    let _getItemKeyResult = null;
    if (arg0.getItemCount(arg0.data) > num) {
      _getItemKeyResult = closure_1_23._getItemKey(arg0, num);
    }
    let tmp4 = null;
    if (arg0.maintainVisibleContentPosition != null) {
      tmp4 = null;
      if (firstVisibleItemKey != null) {
        tmp4 = null;
        if (_getItemKeyResult != null) {
          tmp4 = null;
          if (_getItemKeyResult < firstVisibleItemKey) {
            const renderMask2 = arg1.renderMask;
            const result = closure_1_23._findItemIndexWithKey(arg0, firstVisibleItemKey, itemCount - renderMask2.numCells() + num);
            let diff = null;
            if (result != null) {
              diff = result - num;
            }
            tmp4 = diff;
          }
        }
      }
    }
    const cellsAroundViewport = arg1.cellsAroundViewport;
    const _constrainToItemCount = closure_1_23._constrainToItemCount;
    const obj = closure_1_23;
    if (tmp4 != null) {
      const obj1 = { first: null, last: null };
      obj1.first = cellsAroundViewport.first + tmp4;
      obj1.last = arg1.cellsAroundViewport.last + tmp4;
      tmp9 = obj1;
    } else {
      tmp9 = cellsAroundViewport;
    }
    const result1 = _constrainToItemCount(tmp9, arg0);
    const obj4 = { cellsAroundViewport: null, renderMask: null, firstVisibleItemKey: null, pendingScrollUpdateCount: null };
    obj4.cellsAroundViewport = result1;
    obj4.renderMask = obj._createRenderMask(arg0, result1);
    obj4.firstVisibleItemKey = _getItemKeyResult;
    let num2 = 1;
    if (tmp4 == null) {
      num2 = arg1.pendingScrollUpdateCount;
    }
    obj4.pendingScrollUpdateCount = num2;
    return obj4;
  }
}
