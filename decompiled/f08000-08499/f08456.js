function VirtualCollectionSpacer(arg0) {
  const virtualItemCount = arg0.virtualItemCount;
  closure_0 = virtualItemCount;
  closure_1 = arg0.onRenderMoreItems;
  closure_2 = undefined;
  const nativeID = arg0.nativeID;
  const state = closure_1_2.useState(closure_3);
  const iter = state[Symbol.iterator]();
  let nextResult;
  if (iter !== undefined) {
    nextResult = iter.next();
  }
  const SpacerView = nextResult.SpacerView;
  let nextResult1;
  let tmp5 = tmp2;
  if (!tmp5) {
    tmp5 = tmp7;
    if (!tmp5) {
      nextResult1 = iter.next();
      tmp5 = tmp7;
    }
  }
  closure_2 = nextResult1;
  if (!tmp5) {
    iter.return();
  }
  const obj = { itemCount: virtualItemCount, nativeID, onModeChange: function handleModeChange() { /* body not rendered: F10437 */ } };
  return closure_1_3.jsx(SpacerView, obj);
}
