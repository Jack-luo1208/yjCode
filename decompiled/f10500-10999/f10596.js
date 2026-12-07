function f10596(arg0, arg1) {
  let startsWithResult = arg0 === closure_1_1.expandedRouteNames[arg1];
  if (startsWithResult) {
    startsWithResult = arg0.startsWith("(");
  }
  if (startsWithResult) {
    startsWithResult = arg0.endsWith(")");
  }
  return startsWithResult;
}
