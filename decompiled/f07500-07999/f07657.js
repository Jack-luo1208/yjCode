function f7657(arg0) {
  let rounded;
  if (arg0 < 0) {
    const _Math2 = Math;
    rounded = Math.ceil(arg0);
  } else {
    const _Math = Math;
    rounded = Math.floor(arg0);
  }
  return rounded;
}
