function _loop(arg0) {
  closure_0 = arg0;
  if (arg0.regex) {
    const match = closure_2.match(arg0.regex);
    closure_1 = match;
    if (match) {
      let reduced;
      if (arg0.pattern != null) {
        const parts = str.split("/");
        const obj = { pos: -1, matchedParams: null };
        obj.matchedParams = {};
        reduced = parts.reduce(function() { /* body not rendered: F10593 */ }, obj);
      }
      closure_2 = reduced.matchedParams || {};
      const routeNames = arg0.routeNames;
      closure_1 = routeNames.map(() => { /* body not rendered: F10594 */ });
      closure_2 = closure_2.replace(match[1], "");
      return 1;
    }
  } else {
    return 0;
  }
}
