function f10824() {
  const tmp = closure_1_0;
  if (tmp) {
    const destination = closure_2_0.destination;
    let combined = destination;
    if (destination.startsWith("//")) {
      const _HermesInternal = HermesInternal;
      combined = "https:" + destination;
    }
    const obj = closure_3_2();
    obj.openURL(combined);
  }
}
