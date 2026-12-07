function f2380(arg0) {
  let tmp = null;
  if (null != arg0) {
    if (arg0.canonical) {
      let publicInstance;
      if (arg0.canonical.publicInstance) {
        publicInstance = arg0.canonical.publicInstance;
      }
      tmp = publicInstance;
    }
    publicInstance = closure_1_407(arg0);
  }
  return tmp;
}
