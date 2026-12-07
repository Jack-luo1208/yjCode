function parseQueryParams(arg0, arg1, arg2, arg3) {
  closure_129_0 = arg1;
  closure_129_1 = arg2;
  const searchParams = closure_1_2.parseUrlUsingCustomBase(arg0).searchParams;
  closure_129_2 = searchParams;
  const obj = Object.create(null);
  closure_129_3 = obj;
  if (arg3) {
    obj["#"] = arg3.slice(1);
  }
  function _loop() { /* body not rendered: F8781 */ }
  const keys = searchParams.keys();
  const iter = keys[Symbol.iterator]();
  while (iter < undefined) {
    let _loopResult = _loop(iter.next());
    continue;
  }
  let tmp4;
  if (Object.keys(obj).length) {
    tmp4 = obj;
  }
  return tmp4;
}
