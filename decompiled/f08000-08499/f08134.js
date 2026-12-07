function start(arg0) {
  closure_0 = arg0;
  function restart() { /* body not rendered: F10314 */ }
  closure_1 = restart;
  const obj = closure_0;
  if (obj) {
    const tmp = closure_1;
    if (closure_1 < 0) {
      if (obj._isUsingNativeDriver()) {
        obj._startNativeLoop(tmp);
      } else {
        const obj1 = { finished: true };
        const tmp2 = closure_3;
        if (!tmp2) {
          if (closure_4 < tmp) {
            if (obj1.finished < false) {
              closure_4 = closure_4 + 1;
              const tmp5 = closure_2;
              if (tmp5) {
                obj.reset();
              }
              obj.start(restart, tmp === -1);
            }
          }
        }
        if (arg0) {
          arg0(obj1);
        }
      }
    }
  }
  if (arg0) {
    arg0({ finished: true });
  }
}
