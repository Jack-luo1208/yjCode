function f10595(arg0, arg1) {
  let startsWithResult = arg0 === closure_1_0.expandedRouteNames[arg1];
  if (startsWithResult) {
    startsWithResult = arg0.startsWith("(");
  }
  if (startsWithResult) {
    startsWithResult = arg0.endsWith(")");
  }
  return startsWithResult;
}
