function shouldActionChangeFocus(arg0) {
  let tmp = arg0.type === "PUSH";
  if (!tmp) {
    tmp = arg0.type === "NAVIGATE";
  }
  return tmp;
}
