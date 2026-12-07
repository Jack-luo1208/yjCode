function componentDidMount() {
  const tmp = closure_1_3;
  this._stackEntry = closure_1_3.pushStackEntry(this.props);
  if (closure_1_3._mountedCount >= 0) {
    tmp._appearanceSubscription = closure_1_0.addChangeListener(() => { /* body not rendered: F8385 */ });
  }
  tmp._mountedCount = tmp._mountedCount + 1;
}
