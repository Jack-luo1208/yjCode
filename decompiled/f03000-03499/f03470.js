function _setOpacityTo(arg0, arg1) {
  const obj = { toValue: arg0, duration: arg1, easing: null, useNativeDriver: true };
  const timing = closure_1_0.default.timing;
  const anim = this.state.anim;
  const _default = closure_1_0.default;
  const _default2 = closure_1_1.default;
  obj.easing = _default2.inOut(closure_1_1.default.quad);
  const timingResult = timing(anim, obj);
  timingResult.start();
}
