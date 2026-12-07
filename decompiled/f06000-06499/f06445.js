function maybeHideSplashScreen() {
  const tmp = closure_1_6;
  if (!tmp) {
    closure_1_6 = true;
    const _requestAnimationFrame = requestAnimationFrame;
    closure_1_5 = requestAnimationFrame(function() { /* body not rendered: F9378 */ });
  }
}
