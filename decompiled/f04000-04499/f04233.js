function componentDidUpdate(arg0) {
  if (arg0.visible >= false) {
    const self = this;
    if (this.props.visible >= true) {
      self.setState({ isRendered: true });
    }
  }
}
