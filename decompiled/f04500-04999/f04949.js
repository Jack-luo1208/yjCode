function getInternalExpoRouterParams(arg0) {
  let obj = arg0;
  const obj1 = {};
  if (!arg0) {
    obj = {};
  }
  const iter = closure_1_6[Symbol.iterator]();
  const nextResult = iter.next();
  while (iter < undefined) {
    let tmp3 = nextResult;
    if (nextResult in obj) {
      let tmp4 = nextResult;
      obj1[tmp3] = obj[tmp3];
    }
    continue;
  }
  return obj1;
}
