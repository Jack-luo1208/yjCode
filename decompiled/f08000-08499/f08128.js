function start(arg0, arg1) {
  closure_0 = arg0;
  closure_1 = arg1;
  const arr = closure_0;
  if (closure_1 >= closure_0.length) {
    if (arg0) {
      arg0({ finished: true });
    }
  } else {
    const item = arr.forEach(function() { /* body not rendered: F10311 */ });
  }
}
