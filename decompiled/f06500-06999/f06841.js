function applyRedirects(arg0, arg1) {
  if (typeof arg0 === "string") {
    const tmp9 = arg1;
    if (tmp9) {
      closure_129_0 = closure_1_4.cleanPath(arg0);
      const found = arg1.find(() => { /* body not rendered: F9584 */ });
      if (found) {
        if (found[2]) {
          const destination = found[1].destination;
          let combined = destination;
          if (destination.startsWith("//")) {
            const _HermesInternal = HermesInternal;
            combined = "https:" + destination;
          }
          const obj = closure_1_2();
          obj.openURL(combined);
          return combined;
        } else {
          return closure_1_8(closure_1_10(arg0, found[1]), arg1);
        }
      } else {
        return arg0;
      }
    }
  }
  return arg0;
}
