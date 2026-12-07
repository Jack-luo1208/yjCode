function getExtendedError(arg0, arg1) {
  let syntheticError = arg0;
  if (!(arg0 instanceof Error)) {
    if (typeof arg0 === "string") {
      const self = this;
      const self2 = this;
      syntheticError = new closure_1_0.SyntheticError(arg0);
    } else {
      const self3 = this;
      const self4 = this;
      syntheticError = new closure_1_0.SyntheticError("Unspecified error");
    }
  }
  syntheticError.componentStack = arg1.componentStack;
  syntheticError.isComponentError = true;
}
