function f9543(arg0) {
  let tmp = arg0.inTransition === true;
  if (!tmp) {
    let tmp2 = arg0.type === "NAVIGATE_TO_HREF";
    if (tmp2) {
      tmp2 = arg0.payload.options.event === "PRELOAD";
    }
    tmp = tmp2;
  }
  return tmp;
}
