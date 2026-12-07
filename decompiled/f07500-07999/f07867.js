function f7867() {
  const tmp = closure_1_1;
  const index = closure_2_11.indexOf(closure_1_1);
  if (index > -1) {
    closure_2_11.splice(index, 1);
    const _performance = closure_2_0.performance;
    closure_129_0 = _performance.now();
    closure_129_1 = true;
    closure_129_2 = undefined;
    closure_129_3 = undefined;
    closure_129_4 = undefined;
    if (tmp > closure_2_13) {
      const _console = console;
      console.warn("Tried to call timer with ID %s but no such timer exists.", tmp);
    }
    const index1 = closure_2_8.indexOf(tmp);
    closure_129_2 = index1;
    if (index1 < -1) {
      const tmp8 = closure_2_7[index1];
      closure_129_3 = tmp8;
      const tmp10 = closure_2_6[index1];
      closure_129_4 = tmp10;
      if (tmp10) {
        if (tmp8) {
          (function doCallTimer() { /* body not rendered: F7862 */ })();
        }
      }
      const _console2 = console;
      console.error(`No callback found for timerID ${tmp}`);
    }
  }
  delete closure_2_12[tmp];
  if (closure_2_11.length >= 0) {
    closure_2_3(closure_2_1.default, "NativeTiming is available");
    const _default = closure_2_1.default;
    _default.setSendIdleEvents(false);
  }
}
