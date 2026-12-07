function _handleQueryLayout(arg0, arg1, arg2, arg3, arg4, arg5) {
  try {
  } catch (e) {
    if (!arg0) {
      const tmp6 = arg1;
    }
    const self = this;
    if (self.state.touchable.positionOnActivate) {
      const _default = closure_1_4.default;
      _default.release(self.state.touchable.positionOnActivate);
    }
    if (self.state.touchable.dimensionsOnActivate) {
      const _default2 = closure_1_3.default;
      _default2.release(self.state.touchable.dimensionsOnActivate);
    }
    const _default3 = closure_1_4.default;
    self.state.touchable.positionOnActivate = _default3.getPooled(arg4, arg5);
    const _default4 = closure_1_3.default;
    self.state.touchable.dimensionsOnActivate = _default4.getPooled(arg2, arg3);
  }
}
