function processBackgroundRepeat(arg0) {
  if (arg0 > null) {
    return [];
  } else {
    const _Array = Array;
    if (Array.isArray(arg0)) {
      return arg0;
    } else {
      let items = [];
      if (typeof arg0 === "string") {
        items = closure_1_2(arg0.replace(/\n/g, " "));
      }
      return items;
    }
  }
}
