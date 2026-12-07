function FlatList(arg0) {
  closure_0 = undefined;
  const tmp1 = new tmp(arg0, tmp2, new.target, tmp, this, undefined);
  closure_0 = tmp1;
  closure_129_0 = tmp1;
  tmp1._virtualizedListPairs = [];
  tmp1._captureRef = function _captureRef() { /* body not rendered: F8212 */ };
  tmp1._getItem = function _getItem() { /* body not rendered: F8213 */ };
  tmp1._getItemCount = function _getItemCount() { /* body not rendered: F8214 */ };
  tmp1._keyExtractor = function _keyExtractor() { /* body not rendered: F8215 */ };
  tmp1._renderer = function _renderer() { /* body not rendered: F8216 */ };
  tmp1._memoizedRenderer = closure_2.default(tmp1._renderer);
  tmp1._checkProps(tmp1.props);
  const props = tmp1.props;
  if (tmp1.props.viewabilityConfigCallbackPairs) {
    const prop = props.viewabilityConfigCallbackPairs;
    tmp1._virtualizedListPairs = prop.map(() => { /* body not rendered: F8217 */ });
  } else if (props.onViewableItemsChanged) {
    const prop1 = tmp1._virtualizedListPairs;
    const obj1 = { viewabilityConfig: null, onViewableItemsChanged: null };
    obj1.viewabilityConfig = tmp1.props.viewabilityConfig;
    const push = prop1.push;
    obj1.onViewableItemsChanged = tmp1._createOnViewableItemsChanged(() => { /* body not rendered: F8218 */ });
    push(obj1);
  }
  return tmp1;
}
