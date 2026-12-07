function _getOutermostParentListRef() {
  let result;
  let tmp;
  try {
    tmp = closure_1_0;
    result = closure_1_0._isNestedWithSameOrientation();
  } catch (e) {
    if (result) {
      const context = tmp.context;
      return context.getOutermostParentListRef();
    } else {
      return tmp;
    }
  }
}
