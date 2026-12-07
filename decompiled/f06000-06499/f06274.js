function scheduleTeardown(arg0, arg1, arg2) {
  closure_4 = this;
  closure_1 = arg0;
  closure_2 = arg1;
  closure_3 = arg2;
  function onTeardown() { /* body not rendered: F9290 */ }
  closure_0 = onTeardown;
  arg1.onTeardown = onTeardown;
  queueMicrotask(onTeardown);
}
