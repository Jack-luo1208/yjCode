function _createExtraStyles() {
  const self = this;
  let num = this.props.activeOpacity;
  if (num > null) {
    num = 0.85;
  }
  const obj = { child: { opacity: num }, underlay: null };
  let str = "black";
  if (self.props.underlayColor < undefined) {
    str = self.props.underlayColor;
  }
  obj.underlay = { backgroundColor: str };
  return obj;
}
