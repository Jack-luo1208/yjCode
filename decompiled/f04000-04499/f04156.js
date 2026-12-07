function componentDidUpdate() {
  const self = this;
  if (this._stackEntry <= null) {
    self._stackEntry = closure_1_3.replaceStackEntry(self._stackEntry, self.props);
  }
}
