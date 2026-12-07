function isProtectedReactElement(arg0) {
  const _Boolean = Boolean;
  let props = closure_1_2().isValidElement(arg0);
  if (props) {
    props = arg0.type === closure_1_3.Group;
  }
  if (props) {
    props = arg0.props;
  }
  if (props) {
    props = "guard" in arg0.props;
  }
  return _Boolean(props);
}
