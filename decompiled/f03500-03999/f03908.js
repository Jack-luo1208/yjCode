function _initialRenderRegion(arg0) {
  const itemCount = arg0.getItemCount(arg0.data);
  let num = arg0.initialScrollIndex;
  const _Math = Math;
  const _Math2 = Math;
  const diff = itemCount - 1;
  const _Math3 = Math;
  if (num > null) {
    num = 0;
  }
  const maxResult = max(0, min(diff, floor(num)));
  const obj = { first: maxResult, last: Math.min(itemCount, maxResult + closure_1_9.initialNumToRenderOrDefault(arg0.initialNumToRender)) - 1 };
  return obj;
}
