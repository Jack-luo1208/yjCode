function extractIconRenderingMode(arg0) {
  const firstChildOfType = closure_1_3.getFirstChildOfType(arg0.children, closure_1_5.StackToolbarIcon);
  let props;
  if (firstChildOfType != null) {
    props = firstChildOfType.props;
  }
  if (props) {
    if ("renderingMode" in props) {
      return props.renderingMode;
    }
  }
}
