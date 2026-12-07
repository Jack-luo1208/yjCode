function throwAndUnwindWorkLoop(arg0, arg1, arg2, arg3) {
  closure_1_127 = null;
  closure_1_128 = null;
  closure_1_206(arg1);
  closure_1_167 = null;
  closure_1_168 = 0;
  if (closure_1_250(arg0, arg1.return, arg1, arg2, closure_1_333)) {
    closure_1_340 = 1;
    closure_1_248(arg0, closure_1_117(arg2, arg0.current));
    closure_1_332 = null;
  } else if (arg1.flags & 32768) {
    let flag2 = true;
    if (1 < arg3) {
      flag2 = false;
      if (!closure_1_337) {
        flag2 = false;
        if (0 >= (closure_1_333 & 536870912)) {
          closure_1_336 = true;
          if (2 < arg3) {
            if (9 < arg3) {
              if (3 < arg3) {
                flag2 = true;
              }
            }
          }
          const current = closure_1_187.current;
          let tmp7 = null !== current;
          if (tmp7) {
            tmp7 = 13 === current.tag;
          }
          flag2 = true;
          if (tmp7) {
            current.flags = current.flags | 16384;
            flag2 = true;
          }
        }
      }
    }
    closure_1_385(arg1, flag2);
  } else {
    closure_1_384(arg1);
  }
}
