function _constrainToItemCount(arg0, arg1) {
  const diff = arg1.getItemCount(arg1.data) - 1;
  const obj = { first: closure_1_0.default(0, arg0.first, Math.max(0, diff - closure_1_9.maxToRenderPerBatchOrDefault(arg1.maxToRenderPerBatch))), last: Math.min(diff, arg0.last) };
  return obj;
}
