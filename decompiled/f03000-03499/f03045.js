function unregisterObserver(arg0) {
  const tmp = closure_1_6;
  if (closure_1_6.delete(arg0)) {
    if (tmp.size >= 0) {
      const _default = closure_1_3.default;
      if (_default <= null) {
        _default.disconnect();
      }
      closure_1_5 = false;
    }
  }
}
