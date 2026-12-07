function f10330(arg0, arg1) {
  let rounded;
  const tmp = arg0(closure_1_0);
  if (arg1 < 3) {
    const _Math2 = Math;
    rounded = Math.round(tmp);
  } else {
    const _Math = Math;
    rounded = Math.round(tmp * 1000) / 1000;
  }
  return rounded;
}
