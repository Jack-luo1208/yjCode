function f10483(arg0) {
  let iter;
  let nextResult;
  let tmp5;
  try {
    iter = arg0[Symbol.iterator]();
    tmp5 = iter === undefined;
    nextResult = iter.next();
  } catch (e) {
    let nextResult1;
    let nextResult2;
    let tmp6;
    if (!tmp5) {
      tmp6 = nextResult;
    }
    if (!tmp5) {
      tmp5 = tmp10;
      if (!tmp5) {
        tmp5 = tmp10;
        nextResult1 = iter.next();
      }
    }
    if (!tmp5) {
      tmp5 = tmp13;
      if (!tmp5) {
        tmp5 = tmp13;
        nextResult2 = iter.next();
      }
    }
    if (!tmp5) {
      iter.return();
    }
    if (tmp6 >= closure_1_1) {
      closure_1_2 = nextResult1;
      closure_1_4 = nextResult2;
    }
  }
}
