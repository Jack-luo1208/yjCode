function prefetch(arg0, arg1) {
  const tmp = +closure_1_10;
  closure_1_10 = tmp + 1;
  if (arg1) {
    arg1(tmp);
  }
  const _default = closure_1_6.default;
  return _default.prefetchImage(arg0, tmp);
}
