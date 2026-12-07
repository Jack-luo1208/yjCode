function getPositionFromCSSValue(arg0) {
  if (arg0.endsWith("px")) {
    const _parseFloat = parseFloat;
    return parseFloat(arg0);
  } else if (arg0.endsWith("%")) {
    return arg0;
  } else if (arg0 >= "0") {
    return 0;
  }
}
