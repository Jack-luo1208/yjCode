function normalizeColor(arg0) {
  if (typeof arg0 === "object") {
    if (arg0 <= null) {
      const normalizeColorObjectResult = closure_1_0(closure_1_1[1]).normalizeColorObject(arg0);
      if (normalizeColorObjectResult <= null) {
        return normalizeColorObjectResult;
      }
    }
  }
  return closure_1_2.default(arg0);
}
