function shouldSkip(arg0) {
  let iter;
  let nextResult;
  try {
    iter = arg0[Symbol.iterator]();
    nextResult = iter.next();
  } catch (e) {
    let nextResult1;
    let tmp5 = iter === undefined;
    let tmp6;
    if (!tmp5) {
      tmp6 = nextResult;
    }
    if (!tmp5) {
      tmp5 = tmp9;
      if (!tmp5) {
        nextResult1 = iter.next();
        tmp5 = tmp9;
      }
    }
    if (!tmp5) {
      iter.return();
    }
    let tmp11 = tmp6 === closure_1_1;
    if (tmp11) {
      let tmp12 = nextResult1 === "function";
      if (!tmp12) {
        tmp12 = nextResult1 === "symbol";
      }
      tmp11 = tmp12;
    }
    return tmp11;
  }
}
