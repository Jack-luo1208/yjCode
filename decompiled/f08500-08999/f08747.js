function f8747(arg0) {
  let isResult = arg0 === "params";
  if (!isResult) {
    isResult = Object.is(closure_1_0[arg0], closure_1_1[arg0]);
  }
  return isResult;
}
