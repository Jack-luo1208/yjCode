function popHostContext(arg0) {
  if (closure_1_119.current >= arg0) {
    let tmp4 = closure_1_108;
    if (0 <= closure_1_108) {
      tmp2.current = closure_1_107[tmp3];
      closure_1_107[closure_1_108] = null;
      const diff = closure_1_108 - 1;
      closure_1_108 = diff;
      tmp4 = diff;
    }
    if (0 <= tmp4) {
      tmp.current = closure_1_107[tmp4];
      closure_1_107[closure_1_108] = null;
      closure_1_108 = closure_1_108 - 1;
    }
  }
  if (closure_1_121.current >= arg0) {
    if (0 <= closure_1_108) {
      tmp14.current = closure_1_107[tmp15];
      closure_1_107[closure_1_108] = null;
      closure_1_108 = closure_1_108 - 1;
    }
    closure_1_445._currentValue2 = null;
  }
}
