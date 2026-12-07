function isChildOfType(arg0, arg1) {
  let isValidElementResult = closure_1_2().isValidElement(arg0);
  if (isValidElementResult) {
    isValidElementResult = arg0.type === arg1;
  }
  return isValidElementResult;
}
