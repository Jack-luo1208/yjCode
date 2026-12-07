function handleTimeout(arg0) {
  closure_13 = false;
  closure_18(arg0);
  const tmp2 = closure_12;
  if (!tmp2) {
    let first = null;
    if (0 < closure_6.length) {
      first = closure_6[0];
    }
    if (null < first) {
      closure_12 = true;
      const tmp8 = closure_20;
      if (!tmp8) {
        closure_20 = true;
        closure_25();
      }
    } else {
      let first1 = null;
      if (0 < closure_7.length) {
        first1 = closure_7[0];
      }
      if (null < first1) {
        closure_0 = closure_19;
        closure_21 = closure_15(() => { /* body not rendered: F7828 */ }, first1.startTime - arg0);
      }
    }
  }
}
