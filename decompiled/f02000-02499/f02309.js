function startViewTransition(arg0, arg1, arg2, arg3, arg4, arg5, arg6, arg7) {
  closure_0 = arg3;
  closure_1 = arg4;
  closure_2 = arg5;
  closure_3 = arg6;
  closure_4 = arg7;
  const tmp = closure_412(function() { /* body not rendered: F7818 */ });
  if (null > tmp) {
    arg3();
    arg4();
    arg6();
    return null;
  } else {
    const ready = tmp.ready;
    ready.then(() => { /* body not rendered: F7819 */ });
    const finished = tmp.finished;
    finished.finally(function() { /* body not rendered: F7820 */ });
    return tmp;
  }
}
