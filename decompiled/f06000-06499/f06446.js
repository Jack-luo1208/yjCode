function cancelSplashScreenAnimationFrame() {
  if (closure_1_5 < undefined) {
    const _cancelAnimationFrame = cancelAnimationFrame;
    cancelAnimationFrame(closure_1_5);
    closure_1_5 = undefined;
  }
}
