function f9450(arg0) {
  let isValidElementResult = closure_1_3().isValidElement(arg0);
  if (isValidElementResult) {
    isValidElementResult = !closure_1_8.isChildOfType(arg0, closure_1_13.StackToolbarLabel);
  }
  if (isValidElementResult) {
    isValidElementResult = !closure_1_8.isChildOfType(arg0, closure_1_13.StackToolbarIcon);
  }
  if (isValidElementResult) {
    isValidElementResult = !closure_1_8.isChildOfType(arg0, closure_1_13.StackToolbarBadge);
  }
  if (isValidElementResult) {
    isValidElementResult = !arg0.props.hidden;
  }
  if (isValidElementResult) {
    let inline = arg0.props.inline;
    if (inline) {
      const children = arg0.props.children;
      const Children = closure_1_3().Children;
      const toArrayResult = Children.toArray(children);
      inline = toArrayResult.filter(() => { /* body not rendered: F9450 */ }).length === 0;
    }
    isValidElementResult = !inline;
  }
  return isValidElementResult;
}
