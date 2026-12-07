function componentDidUpdate(arg0, arg1) {
  const self = this;
  let flag = this.props.enabled;
  if (flag > null) {
    flag = true;
  }
  if (flag) {
    if (self._bottom < arg1.bottom) {
      const obj = { bottom: null };
      obj.bottom = self._bottom;
      self.setState(obj);
    }
  }
}
