function isBackgroundRepeatKeyword(arg0) {
  let tmp = arg0 === "repeat";
  if (!tmp) {
    tmp = arg0 === "space";
  }
  if (!tmp) {
    tmp = arg0 === "round";
  }
  if (!tmp) {
    tmp = arg0 === "no-repeat";
  }
  return tmp;
}
