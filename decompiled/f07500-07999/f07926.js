function f7926(arg0) {
  let iter;
  let tmp5;
  try {
    iter = arg0[Symbol.iterator]();
    iter.next();
    tmp5 = iter === undefined;
  } catch (e) {
    let nextResult1;
    if (!tmp5) {
      tmp5 = tmp8;
      if (!tmp5) {
        tmp5 = tmp8;
        nextResult1 = iter.next();
      }
    }
    if (!tmp5) {
      iter.return();
    }
    return nextResult1;
  }
}
