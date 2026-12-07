function f6890(arg0, arg1) {
  const tmp = "child" in arg0.props;
  const isValidElementResult = closure_1_5.isValidElement(arg1);
  const obj = closure_1_5;
  if (tmp) {
    if (isValidElementResult) {
      const props = arg0.props;
      return obj.cloneElement(arg1, undefined, props.children(arg1.props.children));
    } else {
      return null;
    }
  } else {
    let tmp3 = null;
    if (isValidElementResult) {
      tmp3 = arg1;
    }
    return tmp3;
  }
}
