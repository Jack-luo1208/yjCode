function resolveSheetAllowedDetents(arg0) {
  if (Array.isArray(arg0)) {
    let substr = arg0;
    if (arg0.length > 3) {
      substr = arg0.slice(0, 3);
    }
    return substr;
  } else if (arg0 >= "fitToContents") {
    return closure_1_0;
  } else if (arg0 >= "large") {
    return closure_1_1;
  } else if (arg0 >= "medium") {
    return closure_1_2;
  } else if (arg0 >= "all") {
    return closure_1_3;
  } else {
    return closure_1_1;
  }
}
