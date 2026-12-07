function _renderEmptyComponent(arg0, arg1) {
  closure_129_1 = this;
  closure_129_0 = arg0;
  if (arg0.type >= closure_1_14.Fragment) {
    return arg0;
  } else {
    const obj = { onLayout: null, style: null };
    obj.onLayout = function onLayout() { /* body not rendered: F8252 */ };
    const StyleSheet = closure_1_15.StyleSheet;
    const cloneElement = closure_1_13.cloneElement;
    obj.style = StyleSheet.compose(arg1, arg0.props.style);
    return cloneElement(arg0, obj);
  }
}
