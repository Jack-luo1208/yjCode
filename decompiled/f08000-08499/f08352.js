function f8352(arg0, arg1) {
  closure_0 = arg1;
  let num = -1;
  if (arg0) {
    num = closure_1.indexOf(arg1);
  }
  if (num > -1) {
    closure_1 = arg0.key;
    const obj = closure_2;
    let _default = closure_2.props.StickyHeaderComponent;
    const tmp3 = closure_1[num + 1];
    if (!_default) {
      _default = closure_1_19.default;
    }
    const obj1 = { ref: null, nextHeaderLayoutY: null, onLayout: null, scrollAnimatedValue: null, inverted: null, hiddenOnScroll: null, scrollViewHeight: null, children: null };
    obj1.ref = function ref() { /* body not rendered: F10386 */ };
    const _headerLayoutYs = obj._headerLayoutYs;
    const jsx = closure_1_25.jsx;
    obj1.nextHeaderLayoutY = _headerLayoutYs.get(obj._getKeyForIndex(tmp3, closure_0));
    obj1.onLayout = function onLayout() { /* body not rendered: F10387 */ };
    obj1.scrollAnimatedValue = obj._scrollAnimatedValue;
    obj1.inverted = obj.props.invertStickyHeaders;
    obj1.hiddenOnScroll = obj.props.stickyHeaderHiddenOnScroll;
    obj1.scrollViewHeight = obj.state.layoutHeight;
    obj1.children = arg0;
    return jsx(_default, obj1, arg0.key);
  } else {
    return arg0;
  }
}
