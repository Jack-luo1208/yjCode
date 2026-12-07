function _receiveSignal(arg0, arg1) {
  closure_129_0 = arg0;
  closure_129_1 = arg1;
  if (arg1.nativeEvent.timestamp <= null) {
    const _default = closure_1_4.default;
    _default.emitEvent(() => { /* body not rendered: F8088 */ });
  }
  const self = this;
  const _touchState = this._touchState;
  const tmp3 = closure_1_6[_touchState];
  let tmp4;
  if (tmp3 != null) {
    tmp4 = tmp3[arg0];
  }
  let tmp5 = tmp4 != null;
  const _default2 = closure_1_5.default;
  if (tmp5) {
    tmp5 = tmp4 !== "ERROR";
  }
  let str3 = "<<host component>>";
  if (typeof self._responderID === "number") {
    str3 = self._responderID;
  }
  _default2(tmp5, "Pressability: Invalid signal `%s` for state `%s` on responder: %s", arg0, _touchState, str3);
  if (_touchState < tmp4) {
    const result = self._performTransitionSideEffects(_touchState, tmp4, arg0, arg1);
    self._touchState = tmp4;
  }
}
