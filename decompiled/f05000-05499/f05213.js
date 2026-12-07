function formatRegexPattern(arg0) {
  const replaced = arg0.replace(/ /g, "%20");
  if (replaced.startsWith(":")) {
    let str10 = "";
    if (replaced.endsWith("?")) {
      str10 = "?";
    }
    const _HermesInternal3 = HermesInternal;
    return "(([^/]+\\/)" + str10 + ")";
  } else if (replaced.startsWith("*")) {
    let str6 = "";
    if (replaced.endsWith("?")) {
      str6 = "?";
    }
    const _HermesInternal2 = HermesInternal;
    return "((.*\\/)" + str6 + ")";
  } else if (closure_1_0.matchGroupName(replaced) <= null) {
    const _HermesInternal = HermesInternal;
    return "(?:" + closure_1_1.escapeStringRegexp(replaced) + "\\/)?";
  } else {
    return closure_1_1.escapeStringRegexp(replaced) + "\\/";
  }
}
