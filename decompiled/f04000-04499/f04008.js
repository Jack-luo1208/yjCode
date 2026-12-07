function render() {
  let CellRendererComponent;
  let ItemSeparatorComponent;
  let horizontal;
  let index;
  let inversionStyle;
  let item;
  let jsxsResult;
  let obj4;
  let onCellLayout;
  let tmp7;
  const self = this;
  const props = this.props;
  ({ CellRendererComponent, ItemSeparatorComponent, horizontal, item, index, inversionStyle, onCellLayout } = props);
  const cellKey = props.cellKey;
  const _renderElementResult = this._renderElement(props.renderItem, props.ListItemComponent, item, index);
  let tmp2 = ItemSeparatorComponent;
  if (!closure_1_2.isValidElement(ItemSeparatorComponent)) {
    let jsxResult = ItemSeparatorComponent;
    if (jsxResult) {
      const obj = {};
      const jsx = closure_1_4.jsx;
      HermesBuiltin.arraySpread(obj, self.state.separatorProps);
      jsxResult = jsx(ItemSeparatorComponent, obj);
    }
    tmp2 = jsxResult;
  }
  if (inversionStyle) {
    let items1;
    const tmp9 = closure_1_6;
    if (horizontal) {
      const items = [, ];
      items[0] = tmp9.rowReverse;
      items[1] = inversionStyle;
      items1 = items;
    } else {
      items1 = [, ];
      items1[0] = tmp9.columnReverse;
      items1[1] = inversionStyle;
    }
    tmp7 = items1;
  } else {
    tmp7 = inversionStyle;
    if (horizontal) {
      const items2 = [, ];
      items2[0] = closure_1_6.row;
      items2[1] = inversionStyle;
      tmp7 = items2;
    }
  }
  const tmp10 = closure_1_4;
  const jsxs = closure_1_4.jsxs;
  if (CellRendererComponent) {
    const obj1 = { cellKey: null, index: null, item: null, style: null, onFocusCapture: null };
    obj1.cellKey = cellKey;
    obj1.index = index;
    obj1.item = item;
    obj1.style = tmp7;
    obj1.onFocusCapture = self._onCellFocusCapture;
    if (onCellLayout) {
      const obj8 = { onLayout: null };
      obj8.onLayout = self._onLayout;
      onCellLayout = obj8;
    }
    HermesBuiltin.arraySpread(obj1, onCellLayout);
    const items3 = [, ];
    items3[0] = _renderElementResult;
    items3[1] = tmp2;
    obj1.children = items3;
    jsxsResult = jsxs(CellRendererComponent, obj1);
    obj4 = tmp10;
  } else {
    const obj9 = { style: null, onFocusCapture: null };
    obj9.style = tmp7;
    obj9.onFocusCapture = self._onCellFocusCapture;
    let tmp12 = onCellLayout;
    const View = closure_1_3.View;
    if (onCellLayout) {
      const obj10 = { onLayout: null };
      obj10.onLayout = self._onLayout;
      tmp12 = obj10;
    }
    HermesBuiltin.arraySpread(obj9, tmp12);
    const items4 = [, ];
    items4[0] = _renderElementResult;
    items4[1] = tmp2;
    obj9.children = items4;
    jsxsResult = jsxs(View, obj9);
    obj4 = tmp10;
  }
  const obj11 = { cellKey: self.props.cellKey, children: jsxsResult };
  return obj4.jsx(closure_1_0.VirtualizedListCellContextProvider, obj11);
}
