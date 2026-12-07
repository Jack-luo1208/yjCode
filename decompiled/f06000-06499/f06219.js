function AllRoutesProtectedWarning() {
  let isFocused;
  let tmp3;
  try {
    isFocused = closure_1_19.useIsFocused();
    tmp3 = closure_1_3;
  } catch (e) {
    const items = [];
    items[0] = isFocused;
    const effect = tmp3().useEffect(function() { /* body not rendered: F9261 */ }, items);
    return null;
  }
}
