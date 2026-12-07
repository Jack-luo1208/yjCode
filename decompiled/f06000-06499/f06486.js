function subscribePopToTopOnParentTabPress(arg0, arg1) {
  closure_0 = arg0;
  closure_1 = arg1;
  const addListener = arg0.addListener;
  let addListenerResult;
  if (addListener != null) {
    addListenerResult = addListener("tabPress", function() { /* body not rendered: F9397 */ });
  }
  return addListenerResult;
}
