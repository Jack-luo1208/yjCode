function f8782(arg0) {
  let startsWith;
  try {
    startsWith = arg0.startsWith;
  } catch (e) {
    if (startsWith("(")) {
      if (arg0.endsWith(")")) {
        const _HermesInternal3 = HermesInternal;
        return "" + arg0 + "?";
      }
    }
    if (arg0.startsWith(":")) {
      let str9 = "";
      if (arg0.endsWith("?")) {
        str9 = "?";
      }
      const _HermesInternal2 = HermesInternal;
      return "(([^/]+\\/)" + str9 + ")";
    } else {
      let str4 = ".*";
      if (arg0 < "*") {
        str4 = closure_1_1.escapeStringRegexp(arg0);
      }
      const _HermesInternal = HermesInternal;
      return "" + str4 + "\\/";
    }
  }
}
