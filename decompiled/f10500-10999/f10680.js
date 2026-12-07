function f10680(arg0) {
  let tmp = arg0;
  if (tmp) {
    tmp = "buttonId" in arg0;
  }
  if (tmp) {
    tmp = arg0.buttonId === closure_1_0.nativeEvent.buttonId;
  }
  return tmp;
}
