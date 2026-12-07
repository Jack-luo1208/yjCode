function timeRemaining() {
  const _performance = closure_2_0.performance;
  return Math.max(0, closure_2_4 - (_performance.now() - closure_1_0));
}
