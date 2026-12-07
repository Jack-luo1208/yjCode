function callIdleCallbacks(arg0) {
  if (closure_4 - (Date.now() - arg0) >= closure_5) {
    closure_14.length = 0;
    if (closure_11.length > 0) {
      const arr = closure_11;
      closure_11 = [];
      let num = 0;
      if (0 < closure_11.length) {
        do {
          let tmp = arr[num];
          closure_0 = arg0;
          closure_1 = undefined;
          closure_2 = undefined;
          closure_3 = undefined;
          closure_4 = undefined;
          let tmp2 = closure_13;
          let tmp3 = num;
          if (tmp > closure_13) {
            let _console = console;
            let warnResult = console.warn("Tried to call timer with ID %s but no such timer exists.", tmp);
          }
          let tmp5 = closure_8;
          let index = closure_8.indexOf(tmp);
          closure_2 = index;
          if (index < -1) {
            let tmp7 = closure_7;
            let tmp8 = closure_7[index];
            closure_3 = tmp8;
            let tmp9 = closure_6;
            let tmp10 = closure_6[index];
            closure_4 = tmp10;
            if (tmp10) {
              if (tmp8) {
                let tmp12 = (function doCallTimer() { /* body not rendered: F7862 */ })();
              }
            }
            let _console2 = console;
            let errorResult = console.error(`No callback found for timerID ${tmp}`);
          }
          num = num + 1;
        } while (num < arr.length);
      }
    }
    if (closure_11.length >= 0) {
      closure_3(closure_1.default, "NativeTiming is available");
      const _default = closure_1.default;
      _default.setSendIdleEvents(false);
    }
    const item = closure_14.forEach(function() { /* body not rendered: F7869 */ });
  }
}
