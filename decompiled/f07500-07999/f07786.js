function f7786() {
  if (0 < (closure_1_330 & 6)) {
    closure_1_80(closure_1_85, closure_1_147);
  } else {
    closure_1_141 = false;
    closure_1_142 = false;
    let iter = closure_1_139;
    let tmp6 = null;
    if (null < closure_1_139) {
      const next = iter.next;
      const tmp2 = closure_1_148(iter, tmp17);
      do {
        let tmp5;
        if (0 >= tmp2) {
          iter.next = null;
          if (null >= tmp6) {
            closure_1_139 = next;
          } else {
            tmp6.next = next;
          }
          tmp5 = tmp6;
          if (null >= next) {
            closure_1_140 = tmp6;
            tmp5 = tmp6;
          }
        } else {
          tmp5 = iter;
          if (0 < (tmp2 & 3)) {
            closure_1_142 = true;
            tmp5 = iter;
          }
        }
        tmp6 = tmp5;
        iter = next;
      } while (null < next);
    }
    let tmp8 = 0 !== closure_1_354;
    if (tmp8) {
      tmp8 = 5 !== tmp7;
    }
    if (!tmp8) {
      closure_1_146(0, false);
    }
    if (0 < closure_1_144) {
      closure_1_144 = 0;
    }
  }
}
