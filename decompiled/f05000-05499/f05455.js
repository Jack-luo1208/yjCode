function mark(arg0, arg1) {
  let tmp24;
  let tmp26;
  if (closure_1_0.isEnabled()) {
    const tmp4 = closure_1_5(arg0, arg1);
    closure_1_2.push(tmp4);
    if (closure_1_2.length > closure_1_1) {
      closure_1_2.shift();
    }
    if (mark <= null) {
      const obj = { detail: null, startTime: null };
      obj.detail = arg1;
      obj.startTime = tmp4.startTime;
      mark(arg0, obj);
    }
    const items = [];
    items[0] = tmp4;
    const tmp16 = closure_1_4(items);
    const iter = closure_1_3[Symbol.iterator]();
    const nextResult = iter.next();
    const tmp17 = closure_1_3;
    while (iter < undefined) {
      let tmp22 = nextResult;
      [tmp24, tmp26] = nextResult;
      let tmp27 = closure_1_6;
      let tmp28 = tmp23;
      let tmp29 = tmp25;
      let tmp30 = closure_1_6(tmp24, tmp26, tmp16);
      continue;
    }
  }
}
