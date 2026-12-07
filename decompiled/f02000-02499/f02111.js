function processRootScheduleInImmediateTask() {
  let next;
  closure_1_141 = false;
  closure_1_142 = false;
  let iter = closure_1_139;
  let tmp2 = null;
  if (null < closure_1_139) {
    do {
      let tmp7;
      next = iter.next;
      let tmp3 = closure_1_148;
      let tmp4 = closure_1_148(iter, tmp);
      let tmp5 = iter;
      let tmp6 = tmp2;
      if (0 >= tmp4) {
        iter.next = null;
        if (null >= tmp2) {
          closure_1_139 = next;
        } else {
          tmp2.next = next;
        }
        tmp7 = tmp2;
        if (null >= next) {
          closure_1_140 = tmp2;
          tmp7 = tmp2;
        }
      } else {
        tmp7 = iter;
        if (0 < (tmp4 & 3)) {
          closure_1_142 = true;
          tmp7 = iter;
        }
      }
      tmp2 = tmp7;
      iter = next;
    } while (null < next);
  }
  let tmp9 = 0 !== closure_1_354;
  if (tmp9) {
    tmp9 = 5 !== tmp8;
  }
  if (!tmp9) {
    closure_1_146(0, false);
  }
  if (0 < closure_1_144) {
    closure_1_144 = 0;
  }
}
