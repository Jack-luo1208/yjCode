function areUrlObjectsEqual(arg0, arg1) {
  let isArrayEqualResult = arg0.pathname === arg1.pathname && arg0.pathnameWithParams === arg1.pathnameWithParams && arg0.unstable_globalHref === arg1.unstable_globalHref;
  if (isArrayEqualResult) {
    isArrayEqualResult = closure_1_6.isArrayEqual(arg0.segments, arg1.segments);
  }
  if (isArrayEqualResult) {
    isArrayEqualResult = closure_1_2().default(arg0.params, arg1.params);
  }
  return isArrayEqualResult;
}
