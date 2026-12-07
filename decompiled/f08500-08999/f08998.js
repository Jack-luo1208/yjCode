function f8998(arg0, arg1) {
  closure_0 = arg0;
  const tmp = closure_1;
  const index = closure_0.index;
  const tmp4 = closure_7;
  const tmp2 = closure_1[arg0.key];
  const tmp3 = closure_4(arg0.key);
  const findIndexResult = closure_7.findIndex(function() { /* body not rendered: F10667 */ });
  let tmp6;
  if (findIndexResult > 0) {
    let key;
    if (tmp4[findIndexResult - 1] != null) {
      key = tmp7.key;
    }
    tmp6 = key;
  }
  let tmp10;
  if (findIndexResult >= 0) {
    let key1;
    if (tmp4[findIndexResult + 1] != null) {
      key1 = tmp11.key;
    }
    tmp10 = key1;
  }
  let tmp14;
  if (tmp6) {
    tmp14 = tmp[tmp6];
  }
  let tmp15;
  if (tmp10) {
    tmp15 = tmp[tmp10];
  }
  const tmp16 = index === arg1;
  const hasItem = closure_8.includes(arg0.key);
  const obj = { index: arg1, focused: tmp16, route: arg0, descriptor: tmp2, previousDescriptor: tmp14, nextDescriptor: tmp15, isPresentationModal: hasItem, hasModalBelow: null, isPreloaded: null, isRemovalPrevented: null, onWillDisappear: null, onWillAppear: null, onAppear: null, onDisappear: null, onDismissed: null, onHeaderBackButtonClicked: null, onNativeDismissCancelled: null, onGestureCancel: null, onSheetDetentChanged: null };
  let tmp19 = closure_9 !== -1;
  const jsx = closure_1_2().jsx;
  const tmp18 = closure_1_22;
  if (tmp19) {
    tmp19 = findIndexResult > closure_9;
  }
  obj.hasModalBelow = tmp19;
  obj.isPreloaded = tmp3;
  obj.isRemovalPrevented = closure_5(arg0.key);
  obj.onWillDisappear = function onWillDisappear() { /* body not rendered: F10668 */ };
  obj.onWillAppear = function onWillAppear() { /* body not rendered: F10669 */ };
  obj.onAppear = function onAppear() { /* body not rendered: F10670 */ };
  obj.onDisappear = function onDisappear() { /* body not rendered: F10671 */ };
  obj.onDismissed = function onDismissed() { /* body not rendered: F10672 */ };
  obj.onHeaderBackButtonClicked = function onHeaderBackButtonClicked() { /* body not rendered: F10673 */ };
  obj.onNativeDismissCancelled = function onNativeDismissCancelled() { /* body not rendered: F10674 */ };
  obj.onGestureCancel = function onGestureCancel() { /* body not rendered: F10675 */ };
  obj.onSheetDetentChanged = function onSheetDetentChanged() { /* body not rendered: F10676 */ };
  return jsx(tmp18, obj, arg0.key);
}
