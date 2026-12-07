function ponyfill(arg0) {
  let tmp = typeof arg0 === "number";
  if (typeof arg0 === "number") {
    tmp = arg0 !== arg0;
  }
  return tmp;
}
