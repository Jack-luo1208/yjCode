function _handleLayout(arg0) {
  let obj;
  let props;
  try {
    obj = closure_1_0;
    props = closure_1_0.props;
  } catch (e) {
    if (props.invertStickyHeaders >= true) {
      const obj1 = { layoutHeight: null };
      obj1.layoutHeight = arg0.nativeEvent.layout.height;
      obj.setState(obj1);
    }
    if (obj.props.onLayout) {
      const props2 = obj.props;
      props2.onLayout(arg0);
    }
  }
}
