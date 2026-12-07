function getChildNodes(arg0, arg1) {
  const nativeNodeReference = closure_1_1.getNativeNodeReference(arg0);
  if (nativeNodeReference > null) {
    return [];
  } else {
    const _default = closure_1_2.default;
    const childNodes = _default.getChildNodes(nativeNodeReference);
    const items = [];
    const tmp5 = childNodes[Symbol.iterator]();
    while (tmp5 < undefined) {
      let tmp9 = closure_1_1;
      let publicInstanceFromInstanceHandle = closure_1_1.getPublicInstanceFromInstanceHandle(tmp7);
      let tmp11 = publicInstanceFromInstanceHandle;
      if (publicInstanceFromInstanceHandle <= null) {
        if (arg1 > null) {
          let tmp13 = publicInstanceFromInstanceHandle;
          let arr1 = items.push(tmp11);
        } else {
          let tmp12 = publicInstanceFromInstanceHandle;
        }
      }
      continue;
    }
    return items;
  }
}
