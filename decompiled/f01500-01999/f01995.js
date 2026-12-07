function f1995() {
  const currentProps = closure_1_2.getCurrentProps(this);
  let nativeID = currentProps.id;
  if (nativeID > null) {
    nativeID = currentProps.nativeID;
  }
  let str = "";
  if (typeof nativeID === "string") {
    str = nativeID;
  }
  return str;
}
