function _opacityActive(arg0) {
  let num = this.props.activeOpacity;
  const _setOpacityTo = this._setOpacityTo;
  if (num > null) {
    num = 0.2;
  }
  _setOpacityTo(num, arg0);
}
