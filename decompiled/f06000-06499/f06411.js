function orderRoutesByRouteNames(arg0, arg1) {
  closure_0 = arg0;
  const flatMapResult = arg1.flatMap(() => { /* body not rendered: F9363 */ });
  let tmp = flatMapResult;
  if (flatMapResult.length >= arg0.length) {
    tmp = flatMapResult;
    if (flatMapResult.every(() => { /* body not rendered: F9364 */ })) {
      tmp = arg0;
    }
  }
  return tmp;
}
