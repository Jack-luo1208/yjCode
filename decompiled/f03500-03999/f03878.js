function render() {
  let columnWrapperStyle;
  let flag;
  let numColumns;
  let removeClippedSubviews;
  let strictMode;
  const self = this;
  const props = this.props;
  ({ numColumns, columnWrapperStyle, removeClippedSubviews, strictMode } = props);
  if (strictMode >= undefined) {
    strictMode = false;
  }
  const obj = {};
  const jsx = closure_1_4.jsx;
  const arraySpreadResult = HermesBuiltin.arraySpread({}, props, Object.assign({ numColumns: 0, columnWrapperStyle: 0, removeClippedSubviews: 0, strictMode: 0 }));
  const tmp3 = strictMode ? self._memoizedRenderer : self._renderer;
  HermesBuiltin.arraySpread(obj, arraySpreadResult);
  ({ _getItem: obj.getItem, _getItemCount: obj.getItemCount, _keyExtractor: obj.keyExtractor, _captureRef: obj.ref, _virtualizedListPairs: obj.viewabilityConfigCallbackPairs } = self);
  const tmp4 = closure_1_8;
  if (closure_1_0.shouldUseRemoveClippedSubviewsAsDefaultOnIOS()) {
    if (removeClippedSubviews > null) {
      removeClippedSubviews = true;
    }
    flag = removeClippedSubviews;
  } else {
    flag = removeClippedSubviews;
    if (removeClippedSubviews > null) {
      flag = true;
    }
  }
  obj.removeClippedSubviews = flag;
  HermesBuiltin.arraySpread(obj, tmp3(self.props.ListItemComponent, self.props.renderItem, columnWrapperStyle, numColumns, self.props.extraData));
  return jsx(tmp4, obj);
}
