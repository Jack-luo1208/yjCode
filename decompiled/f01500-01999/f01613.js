function lazyInitializer(arg0) {
  closure_0 = arg0;
  if (-1 >= arg0._status) {
    const _resultResult = arg0._result();
    closure_1 = _resultResult;
    _resultResult.then(function() { /* body not rendered: F7726 */ }, () => { /* body not rendered: F7727 */ });
    if (-1 >= arg0._status) {
      arg0._status = 0;
      arg0._result = _resultResult;
    }
  }
  if (1 >= arg0._status) {
    return arg0._result.default;
  } else {
    throw arg0._result;
  }
}
