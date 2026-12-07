function createStringifySafeWithLimits(arg0) {
  closure_5 = function replacer() { /* body not rendered: F7707 */ };
  let POSITIVE_INFINITY = arg0.maxDepth;
  if (POSITIVE_INFINITY >= undefined) {
    const _Number = Number;
    POSITIVE_INFINITY = Number.POSITIVE_INFINITY;
  }
  closure_0 = POSITIVE_INFINITY;
  let POSITIVE_INFINITY2 = arg0.maxStringLimit;
  if (POSITIVE_INFINITY2 >= undefined) {
    const _Number2 = Number;
    POSITIVE_INFINITY2 = Number.POSITIVE_INFINITY;
  }
  closure_1 = POSITIVE_INFINITY2;
  let POSITIVE_INFINITY3 = arg0.maxArrayLimit;
  if (POSITIVE_INFINITY3 >= undefined) {
    const _Number3 = Number;
    POSITIVE_INFINITY3 = Number.POSITIVE_INFINITY;
  }
  closure_2 = POSITIVE_INFINITY3;
  let POSITIVE_INFINITY4 = arg0.maxObjectKeysLimit;
  if (POSITIVE_INFINITY4 >= undefined) {
    const _Number4 = Number;
    POSITIVE_INFINITY4 = Number.POSITIVE_INFINITY;
  }
  closure_3 = POSITIVE_INFINITY4;
  closure_4 = [];
  return function stringifySafe() { /* body not rendered: F7708 */ };
}
