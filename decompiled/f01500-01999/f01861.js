function createProxyWithCachedProperties(arg0, arg1) {
  closure_0 = arg0;
  const obj = Object.create(arg0);
  closure_1 = obj;
  function _loop() { /* body not rendered: F7759 */ }
  const iter = arg1[Symbol.iterator]();
  while (iter < undefined) {
    let _loopResult = _loop(iter.next());
    continue;
  }
  return obj;
}
