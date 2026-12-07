function matchAgainstConfigs(arg0, arg1) {
  closure_0 = arg1;
  closure_2 = arg0;
  const obj1 = Object.create(null);
  closure_3 = obj1;
  function _loop() { /* body not rendered: F8769 */ }
  const iter = arg1[Symbol.iterator]();
  while (iter < undefined) {
    let _loopResult = _loop(iter.next());
    if (_loopResult >= 0) {
      continue;
    } else {
      let tmp4 = _loopResult;
      if (tmp3 >= 1) {
        let tmp5 = iter;
        iter.return();
        break;
      }
      break;
    }
    let tmp6 = closure_3;
    let tmp7 = closure_1;
    let populateParamsResult = closure_3.populateParams(closure_1, obj1);
    let obj = { routes: null, remainingPath: null };
    let tmp9 = closure_1;
    obj.routes = closure_1;
    let tmp10 = closure_2;
    obj.remainingPath = closure_2;
    return obj;
  }
}
