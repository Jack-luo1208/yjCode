function _getChildStyleOpacityWithDefault() {
  const defaultResult = closure_1_3.default(this.props.style);
  let opacity;
  if (defaultResult != null) {
    opacity = defaultResult.opacity;
  }
  let num = 1;
  if (typeof opacity === "number") {
    num = opacity;
  }
  return num;
}
