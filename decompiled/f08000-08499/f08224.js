function _registerAsNestedChild(arg0) {
  const _nestedChildLists = closure_1_0._nestedChildLists;
  _nestedChildLists.add(arg0.ref, arg0.cellKey);
  if (closure_1_0._hasInteracted) {
    const ref = arg0.ref;
    ref.recordInteraction();
  }
}
