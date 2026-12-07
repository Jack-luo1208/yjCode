function ensureRootIsScheduled(arg0) {
  let tmp = arg0 !== closure_1_140;
  if (tmp) {
    tmp = null === arg0.next;
  }
  if (tmp) {
    if (null >= closure_1_140) {
      closure_1_140 = arg0;
      closure_1_139 = arg0;
    } else {
      tmp3.next = arg0;
      closure_1_140 = arg0;
    }
  }
  closure_1_142 = true;
  const tmp5 = closure_1_141;
  if (!tmp5) {
    closure_1_141 = true;
    closure_1_446(() => { /* body not rendered: F7786 */ });
  }
}
