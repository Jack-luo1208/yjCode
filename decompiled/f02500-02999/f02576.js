function callTimers(arg0) {
  let num;
  closure_3(arg0.length !== 0, "Cannot call `callTimers` with an empty list of IDs.");
  closure_14.length = 0;
  for (let num = 0; num < arg0.length; num = num + 1) {
    let tmp2 = arg0[num];
    closure_0 = 0;
    closure_1 = undefined;
    closure_2 = undefined;
    closure_3 = undefined;
    closure_4 = undefined;
    let tmp3 = closure_13;
    let tmp4 = num;
    if (tmp2 > closure_13) {
      let _console = console;
      let warnResult = console.warn("Tried to call timer with ID %s but no such timer exists.", tmp2);
    }
    let tmp6 = closure_8;
    let index = closure_8.indexOf(tmp2);
    closure_2 = index;
    if (index < -1) {
      let tmp8 = closure_7;
      let tmp9 = closure_7[index];
      closure_3 = tmp9;
      let tmp10 = closure_6;
      let tmp11 = closure_6[index];
      closure_4 = tmp11;
      if (tmp11) {
        if (tmp9) {
          let tmp13 = (function doCallTimer() { /* body not rendered: F7862 */ })();
        }
      }
      let _console2 = console;
      let errorResult = console.error(`No callback found for timerID ${tmp2}`);
    }
  }
  const tmp14 = closure_14;
  const length = closure_14.length;
  if (length > 0) {
    let tmp15 = tmp14;
    if (length > 1) {
      let num2 = 1;
      tmp15 = tmp14;
      if (1 < length) {
        do {
          let tmp17 = closure_18;
          let fn = function() { /* body not rendered: F7868 */ };
          let tmp18 = closure_14;
          let timerId = closure_18.setTimeout(fn.bind(null, closure_14[num2]), 0);
          num2 = num2 + 1;
          tmp15 = closure_14;
        } while (num2 < length);
      }
    }
    throw tmp15[0];
  }
}
