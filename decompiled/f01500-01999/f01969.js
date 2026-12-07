function blur() {
  const self = this;
  const _default = closure_1_0.default;
  const tmp = closure_1_0;
  if (_default.isTextInput(this)) {
    const _default2 = tmp.default;
    _default2.blurTextInput(self);
  } else if (closure_1_3.enableImperativeFocus()) {
    const Commands = closure_1_1.Commands;
    Commands.blur(self);
  }
}
