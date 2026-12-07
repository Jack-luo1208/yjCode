function release(arg0) {
  closure_1_2.default(closure_1_1.default, "NativeBlobModule is available.");
  closure_1_4.unregister(arg0);
  const tmp = closure_1_1;
  if (!closure_1_4.has(arg0)) {
    const _default = tmp.default;
    _default.release(arg0);
  }
}
