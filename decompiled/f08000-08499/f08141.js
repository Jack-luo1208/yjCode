function f8141(arg0) {
  let tmp = arg0;
  if (!Array.isArray(arg0)) {
    const items = [];
    items[0] = arg0;
    tmp = items;
  }
  const iter = tmp[Symbol.iterator]();
  const nextResult = iter.next();
  while (iter < undefined) {
    let animationId = nextResult.animationId;
    let tmp4 = animationId;
    let tmp6 = closure_1_15[animationId];
    if (tmp6) {
      let tmp8 = tmp6;
      let tmp9 = nextResult;
      let tmp7Result = tmp7(tmp3);
      delete tmp5[animationId];
    }
    continue;
  }
}
