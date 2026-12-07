function start(arg0, arg1, arg2, arg3, arg4) {
  closure_129_0 = this;
  super_.start(arg0, arg1, arg2, arg3, arg4);
  this._lastValue = arg0;
  this._fromValue = arg0;
  this._onUpdate = arg1;
  this._startTime = closure_1_1.getCurrentAnimationTime();
  if (!this.__startAnimationIfNative(arg4)) {
    const _requestAnimationFrame = requestAnimationFrame;
    this._animationFrame = requestAnimationFrame(function() { /* body not rendered: F8179 */ });
  }
}
