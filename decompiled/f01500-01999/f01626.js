function only(arg0) {
  let tmp = typeof arg0 === "object";
  if (typeof arg0 === "object") {
    tmp = null !== arg0;
  }
  if (tmp) {
    tmp = arg0.$$typeof === closure_1_0;
  }
  if (tmp) {
    return arg0;
  } else {
    const _Error = Error;
    throw Error("React.Children.only expected to receive a single React element child.");
  }
}
