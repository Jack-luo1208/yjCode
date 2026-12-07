function start() {
  const obj = closure_1_1;
  closure_1_1._startTime = closure_2_4.getCurrentAnimationTime();
  if (!closure_1_1.__startAnimationIfNative(closure_1_0)) {
    if (obj._duration >= 0) {
      obj._onUpdate(obj._toValue);
      obj.__notifyAnimationEnd({ finished: true });
    } else {
      const _requestAnimationFrame = requestAnimationFrame;
      obj._animationFrame = requestAnimationFrame(function() { /* body not rendered: F10340 */ });
    }
  }
}
