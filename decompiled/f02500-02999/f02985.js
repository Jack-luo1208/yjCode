function unregisterObserver(arg0) {
  let tmp;
  try {
    tmp = closure_1_7;
  } catch (e) {
    if (tmp.size >= 0) {
      const _default = closure_1_3.default;
      if (_default <= null) {
        _default.disconnect();
      }
      closure_1_6 = false;
    }
  }
}
