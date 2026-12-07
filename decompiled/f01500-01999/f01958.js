function getElementById(arg0) {
  const _default = closure_1_7.default;
  const element = _default.getElementById(this._rootTag, arg0);
  if (element > null) {
    return null;
  } else {
    const publicInstanceFromInstanceHandle = closure_1_1.getPublicInstanceFromInstanceHandle(element);
    let tmp5 = null;
    if (publicInstanceFromInstanceHandle instanceof closure_1_5.default) {
      tmp5 = publicInstanceFromInstanceHandle;
    }
    return tmp5;
  }
}
