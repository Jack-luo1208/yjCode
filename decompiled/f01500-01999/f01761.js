function processBackgroundPosition(arg0) {
  if (arg0 > null) {
    return [];
  } else {
    let items;
    if (typeof arg0 === "string") {
      items = closure_1_1(arg0.replace(/\n/g, " "));
    } else {
      items = [];
      const _Array = Array;
      if (Array.isArray(arg0)) {
        items = arg0;
      }
    }
    return items;
  }
}
