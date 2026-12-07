function _checkProps(arg0) {
  let columnWrapperStyle;
  let getItem;
  let getItemCount;
  let horizontal;
  let onViewableItemsChanged;
  let viewabilityConfigCallbackPairs;
  ({ getItem, onViewableItemsChanged } = arg0);
  let num = this.props.numColumns;
  ({ getItemCount, horizontal, columnWrapperStyle, viewabilityConfigCallbackPairs } = arg0);
  if (num > null) {
    num = 1;
  }
  const tmp = closure_1_7;
  const tmp2 = !getItem && !getItemCount;
  tmp(tmp2, "FlatList does not support custom data formats.");
  if (num > 1) {
    tmp(!horizontal, "numColumns does not support horizontal.");
  } else {
    tmp(!columnWrapperStyle, "columnWrapperStyle not supported for single column lists");
  }
  if (onViewableItemsChanged) {
    onViewableItemsChanged = viewabilityConfigCallbackPairs;
  }
  tmp(!onViewableItemsChanged, "FlatList does not support setting both onViewableItemsChanged and viewabilityConfigCallbackPairs.");
}
