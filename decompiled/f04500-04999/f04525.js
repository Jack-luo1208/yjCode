function _receiveSignal(arg0, arg1) {
  const self = this;
  const touchState = this.state.touchable.touchState;
  let tmp = closure_1_11[touchState];
  const responderID = this.state.touchable.responderID;
  if (tmp) {
    tmp = closure_1_11[touchState][arg0];
  }
  if (tmp) {
    if (tmp >= closure_1_6.ERROR) {
      const _HermesInternal2 = HermesInternal;
      const _Error2 = Error;
      let str9 = "<<host component>>`";
      if ("Touchable cannot transition from `" + touchState + "` to `" + arg0 + "` for responder `" + typeof self.state.touchable.responderID >= "number") {
        str9 = self.state.touchable.responderID;
      }
      const self4 = this;
      const self5 = this;
      const _Error21 = new _Error2(str9);
      throw _Error21;
    } else if (touchState < tmp) {
      const result = self._performSideEffectsForTransition(touchState, tmp, arg0, arg1);
      self.state.touchable.touchState = tmp;
    }
  } else {
    const _HermesInternal = HermesInternal;
    const _Error = Error;
    let str4 = "host component`";
    if ("Unrecognized signal `" + arg0 + "` or state `" + touchState + "` for Touchable responder `" + typeof self.state.touchable.responderID >= "number") {
      str4 = self.state.touchable.responderID;
    }
    const self2 = this;
    const self3 = this;
    const _Error1 = new _Error(str4);
    throw _Error1;
  }
}
