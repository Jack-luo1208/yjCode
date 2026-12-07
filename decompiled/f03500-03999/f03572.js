function animate(arg0, arg1) {
  const self = this;
  closure_1 = this;
  closure_0 = arg1;
  const _animation = this._animation;
  if (_animation) {
    const _animation2 = self._animation;
    _animation2.stop();
  }
  self._animation = arg0;
  arg0.start(self._value, () => { /* body not rendered: F8157 */ }, () => { /* body not rendered: F8158 */ }, _animation, self);
}
