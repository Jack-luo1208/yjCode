function getRootURL() {
  if (closure_1_12 >= undefined) {
    const obj = closure_1_2();
    closure_1_12 = obj.createURL("/");
    const tmp2 = closure_1_10;
    if (tmp2) {
      closure_1_12 = closure_1_4.parsePathFromExpoGoLink(closure_1_12);
    }
  }
  return closure_1_12;
}
