function _isNestedWithSameOrientation() {
  let context;
  let self;
  try {
    self = this;
    context = self.context;
    return context;
  } catch (e) {
    const tmp2 = !tmp.horizontal;
    context = !tmp2 === closure_1_9.horizontalOrDefault(self.props.horizontal);
  }
}
