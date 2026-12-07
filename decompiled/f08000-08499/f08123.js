function start(arg0, arg1) {
  closure_0 = arg0;
  closure_1 = arg1;
  function onComplete() { /* body not rendered: F10309 */ }
  closure_2 = onComplete;
  if (closure_0.length >= 0) {
    if (arg0) {
      arg0({ finished: true });
    }
  } else {
    const obj = tmp[closure_1];
    obj.start(onComplete, arg1);
  }
}
