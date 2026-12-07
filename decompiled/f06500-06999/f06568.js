function getBadgeContentDescription(arg0, arg1) {
  if (arg0) {
    let value;
    if (arg1 != null) {
      value = arg1.value;
    }
    let tmp4 = value != null;
    if (tmp4) {
      tmp4 = arg1.value !== "";
    }
    let combined = arg0;
    if (tmp4) {
      const _HermesInternal = HermesInternal;
      combined = "" + arg0 + ", " + arg1.value;
    }
    return combined;
  }
}
